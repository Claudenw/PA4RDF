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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Method;
import java.util.List;
import org.apache.jena.ontology.models.ModelMakerImpl;
import org.apache.jena.ontology.models.SimpleGraphMaker;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.Resource;
import org.apache.jena.util.iterator.ExtendedIterator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.xenei.jena.entities.testing.abst.TestPropertyRenamingInterface;
import org.xenei.jena.entities.testing.iface.TestInterface;

public class ResourceEntityProxyTest {

  private Model model;
  private EntityManager manager;

  @BeforeEach
  public void setup() {
    model = new ModelMakerImpl(new SimpleGraphMaker()).createDefaultModel();
    manager = EntityManagerFactory.getEntityManager();
  }

  @Test
  public void testGetEntityManger() throws IllegalArgumentException, MissingAnnotation {
    final Resource r = model.createResource("http://localhost/foo");
    final ResourceWrapper ti1 = (ResourceWrapper) manager.read(r, TestInterface.class);
    assertEquals(manager, ti1.getEntityManager());
  }

  @Test
  public void testGetResource() throws IllegalArgumentException, MissingAnnotation {
    final Resource r = model.createResource("http://localhost/foo");
    final ResourceWrapper ti1 = (ResourceWrapper) manager.read(r, TestInterface.class);
    assertEquals(r, ti1.getResource());
  }

  @Test
  public void testGetSubjectInfo() throws IllegalArgumentException, MissingAnnotation {
    final Resource r = model.createResource("http://localhost/foo");
    final ResourceWrapper ti1 = (ResourceWrapper) manager.read(r, TestInterface.class);
    SubjectInfo info = ti1.getSubjectInfo();
    assertEquals(TestInterface.class, info.getImplementedClass());
  }

  @Test
  public void testEquality() throws MissingAnnotation {
    final Resource r = model.createResource("http://localhost/foo");
    final TestInterface ti1 = manager.read(r, TestInterface.class);
    final TestInterface ti2 = manager.read(r, TestInterface.class);

    assertEquals(ti1, ti2);
    assertEquals(ti2, ti1);
    assertEquals(ti1.hashCode(), ti2.hashCode());
  }

  @Test
  public void testParsing() throws Exception {
    final Resource r = model.createResource("http://localhost/foo");
    manager.read(r, TestInterface.class);
    final SubjectInfo ci = manager.getSubjectInfo(TestInterface.class);
    final String namespaceStr = "http://localhost/test#";

    assertEquals(TestInterface.class, ci.getImplementedClass());

    PredicateInfo pi = null;
    Method m = null;

    // BAR test

    m = TestInterface.class.getMethod("setBar", String.class);
    pi = ci.getPredicateInfo(m);
    assertEquals("setBar", pi.getMethodName());
    assertEquals(namespaceStr, pi.getNamespace());
    assertEquals(namespaceStr + "bar", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());

    m = TestInterface.class.getMethod("getBar");
    pi = ci.getPredicateInfo(m);
    assertEquals("getBar", pi.getMethodName());
    assertEquals(namespaceStr, pi.getNamespace());
    assertEquals(namespaceStr + "bar", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());

    m = TestInterface.class.getMethod("removeBar");
    pi = ci.getPredicateInfo(m);
    assertEquals("removeBar", pi.getMethodName());
    assertEquals(namespaceStr, pi.getNamespace());
    assertEquals(namespaceStr + "bar", pi.getUriString());
    assertEquals(null, pi.getValueClass());

    // BAZ test

    m = TestInterface.class.getMethod("addBaz", String.class);
    pi = ci.getPredicateInfo(m);
    assertEquals("addBaz", pi.getMethodName());
    assertEquals(namespaceStr, pi.getNamespace());
    assertEquals(namespaceStr + "baz", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());

    m = TestInterface.class.getMethod("getBaz");
    pi = ci.getPredicateInfo(m);
    assertEquals("getBaz", pi.getMethodName());
    assertEquals(namespaceStr, pi.getNamespace());
    assertEquals(namespaceStr + "baz", pi.getUriString());
    assertEquals(ExtendedIterator.class, pi.getValueClass());

    m = TestInterface.class.getMethod("removeBaz", String.class);
    pi = ci.getPredicateInfo(m);
    assertEquals("removeBaz", pi.getMethodName());
    assertEquals(namespaceStr, pi.getNamespace());
    assertEquals(namespaceStr + "baz", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());

    // flag test

    m = TestInterface.class.getMethod("setFlag", Boolean.class);
    pi = ci.getPredicateInfo(m);
    assertEquals("setFlag", pi.getMethodName());
    assertEquals(namespaceStr, pi.getNamespace());
    assertEquals(namespaceStr + "flag", pi.getUriString());
    assertEquals(Boolean.class, pi.getValueClass());

    m = TestInterface.class.getMethod("isFlag");
    pi = ci.getPredicateInfo(m);
    assertEquals("isFlag", pi.getMethodName());
    assertEquals(namespaceStr, pi.getNamespace());
    assertEquals(namespaceStr + "flag", pi.getUriString());
    assertEquals(Boolean.class, pi.getValueClass());

    m = TestInterface.class.getMethod("removeFlag");
    pi = ci.getPredicateInfo(m);
    assertEquals("removeFlag", pi.getMethodName());
    assertEquals(namespaceStr, pi.getNamespace());
    assertEquals(namespaceStr + "flag", pi.getUriString());
    assertEquals(null, pi.getValueClass());
  }

  @Test
  public void testPropertyRenaming() throws SecurityException, NoSuchMethodException {
    final SubjectInfo ci = manager.getSubjectInfo(TestPropertyRenamingInterface.class);
    final String namespace = "http://localhost/different#";

    assertEquals(TestPropertyRenamingInterface.class, ci.getImplementedClass());

    PredicateInfo pi = null;
    Method m = null;

    // BAR test

    m = TestPropertyRenamingInterface.class.getMethod("setFoomer2", String.class);
    pi = ci.getPredicateInfo(m);
    assertEquals("setFoomer2", pi.getMethodName());
    assertEquals(namespace, pi.getNamespace());
    assertEquals(namespace + "foo2", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());

    m = TestPropertyRenamingInterface.class.getMethod("getFoomer2");
    pi = ci.getPredicateInfo(m);
    assertEquals("getFoomer2", pi.getMethodName());
    assertEquals(namespace, pi.getNamespace());
    assertEquals(namespace + "foo2", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());

    m = TestPropertyRenamingInterface.class.getMethod("removeFoomer2");
    pi = ci.getPredicateInfo(m);
    assertEquals("removeFoomer2", pi.getMethodName());
    assertEquals(namespace, pi.getNamespace());
    assertEquals(namespace + "foo2", pi.getUriString());
    assertEquals(null, pi.getValueClass());

    // BAZ test

    m = TestPropertyRenamingInterface.class.getMethod("addFoomer", String.class);
    pi = ci.getPredicateInfo(m);
    assertEquals("addFoomer", pi.getMethodName());
    assertEquals(namespace, pi.getNamespace());
    assertEquals(namespace + "foo", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());

    m = TestPropertyRenamingInterface.class.getMethod("getFoomer");
    pi = ci.getPredicateInfo(m);
    assertEquals("getFoomer", pi.getMethodName());
    assertEquals(namespace, pi.getNamespace());
    assertEquals(namespace + "foo", pi.getUriString());
    assertEquals(ExtendedIterator.class, pi.getValueClass());

    m = TestPropertyRenamingInterface.class.getMethod("removeFoomer", String.class);
    pi = ci.getPredicateInfo(m);
    assertEquals("removeFoomer", pi.getMethodName());
    assertEquals(namespace, pi.getNamespace());
    assertEquals(namespace + "foo", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());

    // flag test

    m = TestPropertyRenamingInterface.class.getMethod("setFoomer3", Boolean.class);
    pi = ci.getPredicateInfo(m);
    assertEquals("setFoomer3", pi.getMethodName());
    assertEquals(namespace, pi.getNamespace());
    assertEquals(namespace + "foo3", pi.getUriString());
    assertEquals(Boolean.class, pi.getValueClass());

    m = TestPropertyRenamingInterface.class.getMethod("isFoomer3");
    pi = ci.getPredicateInfo(m);
    assertEquals("isFoomer3", pi.getMethodName());
    assertEquals(namespace, pi.getNamespace());
    assertEquals(namespace + "foo3", pi.getUriString());
    assertEquals(Boolean.class, pi.getValueClass());

    m = TestPropertyRenamingInterface.class.getMethod("removeFoomer3");
    pi = ci.getPredicateInfo(m);
    assertEquals("removeFoomer3", pi.getMethodName());
    assertEquals(namespace, pi.getNamespace());
    assertEquals(namespace + "foo3", pi.getUriString());
    assertEquals(null, pi.getValueClass());
  }

  @Test
  public void testSingleGetSetRemove() throws Exception {
    final Resource r = model.createResource("http://localhost/foo");
    final TestInterface ti1 = manager.read(r, TestInterface.class);

    ti1.setBar("foo");
    assertEquals("foo", ti1.getBar());
    ti1.removeBar();
    assertEquals(null, ti1.getBar());

    ti1.addBaz("foo");
    ti1.addBaz("foo2");
    List<String> result = ti1.getBaz().toList();
    assertEquals(2, result.size());
    assertTrue(result.contains("foo"));
    assertTrue(result.contains("foo2"));
    ti1.removeBaz("foo");
    result = ti1.getBaz().toList();
    assertEquals(1, result.size());
    assertTrue(result.contains("foo2"));
    ti1.removeBaz("foo2");
    result = ti1.getBaz().toList();
    assertEquals(0, result.size());

    ti1.setFlag(true);
    assertTrue(ti1.isFlag());
    ti1.setFlag(false);
    assertTrue(!ti1.isFlag());
    ti1.removeFlag();
    assertNull(ti1.isFlag());
  }
}
