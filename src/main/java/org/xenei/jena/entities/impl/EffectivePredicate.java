/*
 * Copyright 2012, XENEI.com
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.xenei.jena.entities.impl;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.apache.jena.rdf.model.RDFNode;
import org.xenei.jena.entities.annotations.Predicate;
import org.xenei.jena.entities.annotations.Subject;
import org.xenei.jena.entities.annotations.URI;

/**
 * A class that mimics the Predicate annotation but allows processing to modify the values.
 *
 * @see org.xenei.jena.entities.annotations.Predicate
 */
public class EffectivePredicate {
  boolean upcase = false;
  String name = "";
  String namespace = "";
  String literalType = "";
  Class<?> type = null;
  boolean emptyIsNull = true;
  boolean impl = false;
  List<Method> postExec = null;

  /** Private constructor for static use */
  private EffectivePredicate() {}

  /**
   * Creates a copy of the effective predicate with instance specific values set to null.
   *
   * @param ep the EffectivePredicate to copy.
   * @return a new EffectivePredicate with instance specific values set to null.
   */
  public static EffectivePredicate from(final EffectivePredicate ep) {
    return new EffectivePredicate().merge(ep);
  }

  /**
   * Creates an EffectivePredicate from a predicate.
   *
   * @param predicate the predicate to make a copy of.
   * @return an EffectivePredicate derived from the Predicate.
   */
  public static EffectivePredicate from(final Predicate predicate) {
    return new EffectivePredicate().merge(predicate);
  }

  /**
   * Create an EffectivePredicate from a Method definition.
   *
   * @param method the method definition.
   */
  public EffectivePredicate(final Method method) {
    if (method != null) {
      if (method.getParameterTypes().length > 0) {
        Arrays.stream(method.getParameterAnnotations()[0])
            .filter(a -> a instanceof URI)
            .findAny()
            .ifPresent(x -> this.type = URI.class);
      }

      final Subject s = method.getDeclaringClass().getAnnotation(Subject.class);
      if (s != null) {
        this.namespace = s.namespace();
      }
      Predicate p = method.getAnnotation(Predicate.class);

      if (p != null) {
        merge(p);
        if (StringUtils.isNotBlank(p.postExec())) {
          String mName = p.postExec().trim();
          try {
            Method peMethod;
            Class<?> argType;
            final ActionType actionType = ActionType.parse(method.getName());
            argType =
                switch (actionType) {
                  case GETTER -> method.getReturnType();
                  case SETTER, EXISTENTIAL, REMOVER -> {
                    if (method.getParameterTypes().length != 1) {
                      throw new RuntimeException(
                          String.format("%s does not have a single parameter", method));
                    }
                    yield method.getParameterTypes()[0];
                  }
                };
            peMethod = method.getDeclaringClass().getMethod(mName, argType);
            if (argType.equals(peMethod.getReturnType())) {
              addPostExec(peMethod);
            } else {
              throw new RuntimeException(
                  String.format("%s does not return its parameter type", peMethod));
            }
          } catch (NoSuchMethodException | SecurityException e) {
            throw new RuntimeException("Error parsing predicate annotation", e);
          } catch (IllegalArgumentException e) {
            throw new RuntimeException("Error parsing predicate annotation action type", e);
          }
        }
      }
      if (StringUtils.isBlank(name)) {
        try {
          final ActionType actionType = ActionType.parse(method.getName());
          setName(actionType.extractName(method.getName()));
        } catch (final IllegalArgumentException e) {
          // expected when not an action method.
        }
      }
    }
  }

  /**
   * Add a collection of postExec method.
   *
   * @param peMethods the methods to add.
   */
  public void addPostExec(Collection<Method> peMethods) {
    peMethods.forEach(this::addPostExec);
  }

  /**
   * Add a postExec method
   *
   * @param peMethod the post exec method.
   */
  public synchronized void addPostExec(Method peMethod) {
    if (postExec == null) {
      postExec = new ArrayList<>();
    }
    if (!postExec.contains(peMethod)) {
      postExec.add(peMethod);
    }
  }

  /**
   * Gets the empty is null flag.
   * @return {@code true} if empty strings should be considered as null values.
   */
  public boolean emptyIsNull() {
    return emptyIsNull;
  }

  /**
   * Gets the implemented flag.
   * @return {@code true} if the method has a concrete implementation that should be overridden.
   */
  public boolean impl() {
    return impl;
  }

  /**
   * Determines if the class of the data object is not set.
   * @return {@code trye} if the class of the data object is not set.
   */
  public boolean isTypeNotSet() {
    return type == null;
  }

  /**
   * Gets the literal type if set.
   * @return the lister type string or an empty string if not set.
   */
  public String literalType() {
    return literalType;
  }

  /**
   * Merges another effective predicate into this one.
   * @param effectivePredicate the effective predicate to merge
   * @return this EffectivePredicate.
   */
  public EffectivePredicate merge(final EffectivePredicate effectivePredicate) {
    if (effectivePredicate != null) {
      upcase = effectivePredicate.upcase();
      setName(StringUtils.isBlank(effectivePredicate.name()) ? name : effectivePredicate.name());
      namespace =
          StringUtils.isBlank(effectivePredicate.namespace())
              ? namespace
              : effectivePredicate.namespace();
      literalType =
          StringUtils.isBlank(effectivePredicate.literalType())
              ? literalType
              : effectivePredicate.literalType();
      type = RDFNode.class.equals(effectivePredicate.type()) ? type : effectivePredicate.type();
      impl |= effectivePredicate.impl();
      if (effectivePredicate.postExec != null) {
        for (Method m : effectivePredicate.postExec) {
          addPostExec(m);
        }
      }
    }
    return this;
  }

  /**
   * Merges a Predicate into this effective predicate.
   * @param predicate the predicae to merge.
   * @return this EffectivePredicate.
   */
  public EffectivePredicate merge(final Predicate predicate) {
    if (predicate != null) {
      upcase = predicate.upcase();
      setName(StringUtils.isBlank(predicate.name()) ? name : predicate.name());
      namespace = StringUtils.isBlank(predicate.namespace()) ? namespace : predicate.namespace();
      literalType =
          StringUtils.isBlank(predicate.literalType()) ? literalType : predicate.literalType();
      type = RDFNode.class.equals(predicate.type()) ? type : predicate.type();
      // type = type!=null ? type : predicate.type();
      emptyIsNull = predicate.emptyIsNull();
      impl |= predicate.impl();
    }
    return this;
  }

  /**
   * Gets the name for the RDF node.
   * @return the "local" name for the RDFNode.
   */
  public String name() {
    return name;
  }

  /**
   * Gets the namespace for the RDF node.
   * @return the namesoace for the RDF node.
   */
  public String namespace() {
    return namespace;
  }

  /**
   * Sets the local name for the RDFNode.
   * if the argument is {@code null} or an empty string no change is attepted.
   * Otherwise, name argument will be upper-cased or lower-cased depending on the state returned by
   * {@link #upcase}.
   * @param name the new local name for the predicate.
   */
  public void setName(final String name) {
    if (StringUtils.isNotBlank(name)) {
      final String s = name.substring(0, 1);
      if (upcase()) {
        this.name = name.replaceFirst(s, s.toUpperCase());
      } else {
        this.name = name.replaceFirst(s, s.toLowerCase());
      }
    }
  }

  /**
   * Gets the class of the object returned by the predicate.
   * If the type is not set then the defalut {@link RDFNode}.class is returned.
   * @return the class of the object returned by the predicate.
   */
  public Class<?> type() {
    return type == null ? RDFNode.class : type;
  }

  /**
   * Determines if the name should be upper-cased
   * @return {@code true} if the name should be uppercased.
   */
  public boolean upcase() {
    return upcase;
  }
}
