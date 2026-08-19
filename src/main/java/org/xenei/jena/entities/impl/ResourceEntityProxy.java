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

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import org.apache.commons.proxy.exception.InvokerException;
import org.apache.jena.rdf.model.Resource;
import org.xenei.jena.entities.EntityManager;
import org.xenei.jena.entities.PredicateInfo;
import org.xenei.jena.entities.ResourceWrapper;
import org.xenei.jena.entities.SubjectInfo;
import org.xenei.jena.entities.annotations.Predicate;

/**
 * Implements the invoker that the proxy uses.
 *
 * <p>This method intercepts the annotated entity methods as well as the
 * ResourceWrapper.getResource() method.
 */
public class ResourceEntityProxy implements InvocationHandler {
  static final Method EQUALS;
  static final Method HASH_CODE;
  static final Method TO_STRING;
  private static final Method GET_RESOURCE;
  private static final Method GET_ENTITY_MANAGER;
  private static final Method GET_SUBJECT_INFO;
  private final Resource resource;
  private final SubjectInfo subjectInfo;
  private final EntityManager entityManager;

  static {
    try {
      EQUALS = Object.class.getMethod("equals", Object.class);
      HASH_CODE = Object.class.getMethod("hashCode");
      TO_STRING = Object.class.getMethod("toString");
      GET_RESOURCE = ResourceWrapper.class.getMethod("getResource");
      GET_ENTITY_MANAGER = ResourceWrapper.class.getMethod("getEntityManager");
      GET_SUBJECT_INFO = ResourceWrapper.class.getMethod("getSubjectInfo");
    } catch (NoSuchMethodException e) {
      throw new ExceptionInInitializerError(e);
    }
  }

  /**
   * The constructor
   *
   * @param entityManager The entity manager to use.
   * @param resource The resource that is being wrapped
   * @param subjectInfo The subjectInfo for the resource.
   */
  public ResourceEntityProxy(
      final EntityManager entityManager, final Resource resource, final SubjectInfo subjectInfo) {
    this.resource = resource;
    this.entityManager = entityManager;
    this.subjectInfo = subjectInfo;
  }

  /** Invokes a method on the proxy. */
  @Override
  public Object invoke(final Object obj, final Method m, final Object[] args) throws Throwable {
    return Modifier.isAbstract(m.getModifiers())
        ? interceptAbstract(obj, m, args)
        : interceptNonAbstract(obj, m, args);
  }

  private Object interceptAbstract(final Object obj, final Method m, final Object[] args)
      throws Throwable {

    /* handle the resource wrapper method calls. */
    // if (ResourceEntityProxy.GET_RESOURCE.equals(m))
    if (GET_RESOURCE.equals(m)) {
      return resource;
    }

    // if (ResourceEntityProxy.GET_RESOURCE.equals(m))
    if (GET_ENTITY_MANAGER.equals(m)) {
      return entityManager;
    }

    if (GET_SUBJECT_INFO.equals(m)) {
      return subjectInfo;
    }

    /* handle the normal annotations */
    SubjectInfo workingInfo = subjectInfo;
    if (m.getDeclaringClass() != subjectInfo.getImplementedClass()) {
      // handle the case where T implements Resource and the method is
      // declared in the Resource interface.
      if (m.getDeclaringClass().isAssignableFrom(Resource.class)
          && Resource.class.isAssignableFrom(subjectInfo.getImplementedClass())) {
        return m.invoke(resource, args);
      } else {
        workingInfo = entityManager.getSubjectInfo(m.getDeclaringClass());
      }
    }
    final PredicateInfo pi = workingInfo.getPredicateInfo(m);

    if (pi == null) {
      if (TypeChecker.canBeSetFrom(
              workingInfo.getImplementedClass(), subjectInfo.getImplementedClass())
          && TypeChecker.canBeSetFrom(workingInfo.getImplementedClass(), Resource.class)) {
        final Class<?>[] argTypes = new Class<?>[args.length];
        for (int i = 0; i < args.length; i++) {
          argTypes[i] = args[i].getClass();
        }
        try {
          final Method resourceMethod = Resource.class.getMethod(m.getName(), argTypes);
          return resourceMethod.invoke(resource, args);
        } catch (final Exception e) {
          // do nothing, throw exception outside of if.
        }
      }
      throw new InvokerException(String.format("Null method (%s) called", m.getName()));
    }

    if (pi instanceof PredicateInfoImpl) {
      Object o = ((PredicateInfoImpl) pi).exec(m, resource, args);
      for (Method peMethod : subjectInfo.getPredicateInfo(m).getPostExec()) {
        o = peMethod.invoke(obj, o);
      }
      return o;
    }

    throw new RuntimeException(
        String.format(
            "Internal PredicateInfo class (%s) not (%s)", pi.getClass(), PredicateInfoImpl.class));
  }

  // non-abstract annotated methods
  // override the implementation unless annotation includes the
  // update=true value -- not implemented
  private Object interceptAnnotatedNonAbstract(
      final Object obj, final Method m, final Object[] args) throws Throwable {
    return interceptAbstract(obj, m, args);
  }

  // handle the cases where the method is not abstract
  private Object interceptNonAbstract(final Object obj, final Method m, final Object[] args)
      throws Throwable {
    // handle the special case methods
    if (TO_STRING.equals(m)) {
      return String.format("%s[%s]", subjectInfo.getClass(), resource);
    }
    if (HASH_CODE.equals(m)) {
      return resource.hashCode();
    }
    if (EQUALS.equals(m)) {
      if (args[0] instanceof ResourceWrapper) {
        return resource.equals(((ResourceWrapper) args[0]).getResource());
      }
      if (args[0] instanceof Resource) {
        return resource.equals(args[0]);
      }
      return false;
    }

    return m.getAnnotation(Predicate.class) != null ?
      interceptAnnotatedNonAbstract(obj, m, args)
            : m.invoke(obj, args);
  }
}
