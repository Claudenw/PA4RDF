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

package org.xenei.jena.entities;

import java.lang.reflect.Method;
import java.util.List;
import org.apache.jena.rdf.model.Property;
import org.xenei.jena.entities.impl.ActionType;

/**
 * Information about the predicate.
 *
 * <p>This class should contain enough information to make translation from graph to instance
 * variables possible.
 */
public interface PredicateInfo {

  /**
   * Gets the action type for the predicate.
   * @return the action type for the predicate.
   */
  ActionType getActionType();

  /**
   * Gets the method name that this predicate info is describing.
   *
   * @return the method name
   */
  String getMethodName();

  /**
   * Gets the namespace URI for the predicate.
   *
   * @return The namespace URI.
   */
  String getNamespace();

  /**
   * Gets the predicate as a property.
   *
   * @return The property for the predicate.
   */
  Property getProperty();

  /**
   * Gets the predicate URI as a string.
   *
   * @return The URI for the predicate.
   */
  String getUriString();

  /**
   * Gets the value class.
   *
   * <p>The value class is the class that is returned (for a getter type method) or the class type
   * of the argument (for a setter type method).
   *
   * @return The class
   */
  Class<?> getValueClass();

  /**
   * Lists the methods to execute after the exec.
   *
   * @return The list of methods to execute after exec.
   */
  List<Method> getPostExec();
}
