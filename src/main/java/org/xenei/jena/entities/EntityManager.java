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

import java.util.Collection;
import org.xenei.jena.entities.annotations.Subject;

/**
 * An Entity Manager to manage instances of entities annotated with the Subject annotation
 *
 * <p>Subject Annotation
 *
 * <p>The EntityManager handles all client interactions with the Jena Model using the annotated
 * classes.
 *
 * @see org.xenei.jena.entities.annotations.Subject
 */
public interface EntityManager {

  /**
   * Get the subject annotation for the class.
   *
   * <p>Returns the Subject annotation if it exists for the class. Searches the super classes for
   * the subject annotation. If no annotation is found in the super classes all the interfaces are
   * searched and the first interface that contains the annotation is returned.
   *
   * @param clazz The class to get the subject for.
   * @return the Subject annotation or null if no annotation is found.
   */
  Subject getSubject(final Class<?> clazz);

  /**
   * Get the SubjectInfo for the class.
   *
   * @param clazz The class to get SubjectInfo for.
   * @return The SubjectInfo
   * @throws IllegalArgumentException if clazz is not properly annotated with Subject annotations.
   */
  SubjectInfo getSubjectInfo(Class<?> clazz);

  /**
   * Determine if target has all the properties required in the Subject( type ) annotation value.
   *
   * <p>If target is not a Resource or ResourceWrapper returns false.
   *
   * @param target The object to check.
   * @param clazz A Subject annotated class.
   * @return true if the resource represented by target has all the required type predicates.
   * @throws IllegalArgumentException if clazz is not a Subject annotated class.
   */
  boolean isInstance(Object target, Class<?> clazz);

  /**
   * Parses the classes in a package (and subpackages) looking for Subject annotated classes.
   *
   * <p>Classes are located using classLoader.getResource(packageAsPath)
   *
   * @see java.lang.ClassLoader#getResources(String)
   *     <p>If any Subject annotated classes are missing required annotations, a log entry is
   *     written. If any Subject annotated classes failed parsing a MissingAnnotation exception is
   *     thrown after all classes have been processed.
   * @param packageName The name of the package to process
   * @throws MissingAnnotation if a subject annotated class has no predicate annotations.
   */
  void parseClasses(String packageName) throws MissingAnnotation;

  /**
   * Parses the classes in an array of packages (and subpackages) looking for Subject annotated
   * classes.
   *
   * <p>Classes are located using classLoader.getResource(packageAsPath)
   *
   * <p>If any Subject annotated classes are missing required annotations, a log entry is written.
   * If any Subject annotated classes failed parsing a MissingAnnotation exception is thrown after
   * all classes have been processed.
   *
   * @param packageNames The array of package names to process
   * @throws MissingAnnotation if a subject annotated class has not predicate annotations.
   * @see java.lang.ClassLoader#getResources(String)
   */
  void parseClasses(String[] packageNames) throws MissingAnnotation;

  /**
   * Make an instance of clazz from source.
   *
   * <p>If source does not pass isInstance() check additional properties are added as required.
   *
   * @see #isInstance(Object, Class)
   * @param source Must either implement Resource or ResourceWrapper interfaces.
   * @param primaryClass The class of the object to be returned.
   * @param secondaryClasses A lost of other classes that are implemented.
   * @param <T> the instance type to return.
   * @return primaryClass instance that also implements ResourceWrapper.
   * @throws MissingAnnotation if any of the classes do not have Subject annotations.
   * @throws IllegalArgumentException if source implements neither Resource nor ResourceWrapper.
   */
  <T> T make(Object source, Class<T> primaryClass, Class<?>... secondaryClasses)
      throws MissingAnnotation;

  /**
   * Read an instance of clazz from source.
   *
   * <p>Does not verify that the resource passes the isInstance() check.
   *
   * @see #isInstance(Object, Class)
   * @param source Must either implement Resource or ResourceWrapper interfaces.
   * @param primaryClass The class of the object to be returned.
   * @param secondaryClasses a list of other classes that are implemented.
   * @param <T> the instance type to return.
   * @return primaryClass instance that also implements ResourceWrapper.
   * @throws MissingAnnotation if any of the classes do not have Subject annotations.
   * @throws IllegalArgumentException if source implements neither Resource nor ResourceWrapper.
   */
  <T> T read(Object source, Class<T> primaryClass, Class<?>... secondaryClasses)
      throws MissingAnnotation, IllegalArgumentException;

  /**
   * Read an instance of clazz from Object source. If source does not have the required types as
   * defined in the Subject annotation of clazz they will be added.
   *
   * <p>This method may modify the graph and should be called within the scope of a transaction if
   * the underlying graph requires them.
   *
   * @param source Must either implement Resource or ResourceWrapper interfaces.
   * @param clazz The class containing the Subject annotation.
   * @param <T> the instance type to return.
   * @return source for chaining
   * @throws MissingAnnotation if clazz does not have Subject annotations.
   * @throws IllegalArgumentException if source implements neither Resource nor ResourceWrapper.
   */
  <T> T addInstanceProperties(final T source, final Class<?> clazz) throws MissingAnnotation;

  /**
   * Calls the target.setX predicate methods with the results of the source.getX predicate methods.
   *
   * @param source The object to copy data from.
   * @param target The object to copy data to.
   * @return The target object for chaining.
   */
  Object update(Object source, Object target);

  /** Reset the entity manager to its initial state. */
  void reset();

  /**
   * Get all known subjects.
   *
   * @return The collection of SubjectInfo objects in this entitymanager
   */
  Collection<SubjectInfo> getSubjects();

  /**
   * Register a listener to this EntityManager.
   *
   * <p>Listeners are held with weak references so if the listener can be garbage collected.
   *
   * @param listener the listener to register.
   */
  void registerListener(Listener listener);

  /**
   * Unregister a listener from this EntityManager.
   *
   * @param listener the listener to remove.
   */
  void unregisterListener(Listener listener);

  /**
   * Identifies a class that is notified when a class is parsed.
   */
  @FunctionalInterface
  interface Listener {
    /**
     * Method called when a class is parsed.
     * @param info the SubjectInfo for the newly parsed class.
     */
    void onParseClass(SubjectInfo info);
  }
}
