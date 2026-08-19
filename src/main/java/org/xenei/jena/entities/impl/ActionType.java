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
import java.util.Collection;
import java.util.Iterator;

/** An enumeration of Action types. */
public enum ActionType {
  /** Indicates a method that gets a value */
  GETTER,
  /** Indicates a method that sets a value */
  SETTER,
  /** Indicates a method that removes a value */
  REMOVER,
  /** Indicates a method that checks for the existence of a value */
  EXISTENTIAL;

  /**
   * Determines if a method accepts/returns multiple arguments.
   * @param method the method to check.
   * @return {@code true} if multiple argument are accepted
   */
  public static boolean isMultiple(final Method method) {
    final ActionType at = ActionType.parse(method.getName());
    return switch (at) {
      case GETTER ->
          Iterator.class.isAssignableFrom(method.getReturnType())
              || Collection.class.isAssignableFrom(method.getReturnType());
      case SETTER -> method.getName().startsWith("set");
      case EXISTENTIAL, REMOVER -> method.getParameterTypes().length > 0;
    };
  }

  /**
   * Parse the action type from the function name.
   *
   * <p>Action types are defined from known function name prefixes. In general the function prefix
   * will define the action type and the remaining portion of the name will define the local name
   * for the predicate. @see @link{ org.xenei.jena.annotations.Predicate }
   *
   * <table>
   * <tr>
   * <th>Function prefix</th>
   * <th>ActionType</th>
   * </tr>
   * <tr>
   * <td>get or is</td>
   * <td>GETTER</td>
   * </tr>
   * <tr>
   * <td>set or add</td>
   * <td>SETTER</td>
   * </tr>
   * <tr>
   * <td>remove</td>
   * <td>REMOVER</td>
   * </tr>
   * <tr>
   * <td>has</td>
   * <td>EXISTENTIAL</td>
   * </tr>
   * <caption>action type definitions</caption>
   * </table>
   *
   * @param functionName The name of the function being parsed.
   * @return ActionType
   * @throws IllegalArgumentException if the function does not have an action type prefix.
   */
  public static ActionType parse(final String functionName) {
    if (functionName.startsWith("get") || functionName.startsWith("is")) {
      return GETTER;
    }
    if (functionName.startsWith("set") || functionName.startsWith("add")) {
      return SETTER;
    }
    if (functionName.startsWith("remove")) {
      return REMOVER;
    }
    if (functionName.startsWith("has")) {
      return EXISTENTIAL;
    }
    throw new IllegalArgumentException(
        String.format("%s is not an action type function", functionName));
  }

  /**
   * Extract the local name portion of the function name/
   *
   * @param name The function name to extract the local portion from.
   * @return The local name.
   * @throws IllegalArgumentException fur unrecognized ActionType instances.
   */
  public String extractName(final String name) {
    return switch (this) {
      case GETTER -> name.startsWith("get") ? name.substring(3) : name.substring(2);
      case SETTER, EXISTENTIAL -> name.substring(3);
      case REMOVER -> name.substring(6);
    };
  }

  /**
   * Test to see if the function name is of this action type.
   *
   * @param functionName The name to test
   * @return true if the function is of this type, false otherwise.
   */
  public boolean isA(final String functionName) {
    if (functionName == null) {
      return false;
    }
    return switch (this) {
      case EXISTENTIAL -> functionName.startsWith("has");
      case GETTER -> functionName.startsWith("get") || functionName.startsWith("is");
      case REMOVER -> functionName.startsWith("remove");
      case SETTER -> functionName.startsWith("set") || functionName.startsWith("add");
    };
  }
}
