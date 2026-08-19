package org.xenei.jena.entities.impl.manager;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.jena.datatypes.TypeMapper;
import org.apache.jena.rdf.model.RDFNode;
import org.junit.jupiter.api.Test;
import org.xenei.jena.entities.impl.ObjectHandler;
import org.xenei.jena.entities.impl.PredicateInfoImpl;
import org.xenei.jena.entities.impl.handlers.EntityHandler;
import org.xenei.jena.entities.impl.handlers.LiteralHandler;
import org.xenei.jena.entities.impl.handlers.ResourceHandler;
import org.xenei.jena.entities.impl.handlers.UriHandler;
import org.xenei.jena.entities.impl.handlers.VoidHandler;
import org.xenei.jena.entities.testing.iface.TestInterface;

public abstract class AbstractSingleValueTest extends BaseAbstractManagerTest {

  protected AbstractSingleValueTest(final Class<?> classUnderTest) {
    super(classUnderTest);
  }

  @Test
  public void testBoolean()
      throws SecurityException,
          NoSuchFieldException,
          IllegalArgumentException,
          IllegalAccessException {
    PredicateInfoImpl pi =
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("isBool", Boolean.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Boolean.class));

    assertEquals("isBool", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Boolean.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "bool", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setBool", Boolean.class);
    assertEquals("setBool", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Boolean.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "bool", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeBool", null);
    assertEquals("removeBool", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertNull(pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "bool", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    final Class<?> c = (Class<?>) Boolean.class.getField("TYPE").get(null);

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("isBool", c);
    assertEquals("isBool", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Boolean.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "bool", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setBool", c);
    assertEquals("setBool", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Boolean.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "bool", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());
  }

  @Test
  public void testChar()
      throws IllegalArgumentException,
          SecurityException,
          IllegalAccessException,
          NoSuchFieldException {
    PredicateInfoImpl pi =
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("getChar", Character.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Character.class));

    assertEquals("getChar", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Character.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "char", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setChar", Character.class);
    assertEquals("setChar", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Character.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "char", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeChar", null);
    assertEquals("removeChar", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertNull(pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "char", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    final Class<?> c = (Class<?>) Character.class.getField("TYPE").get(null);

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getChar", c);
    assertEquals("getChar", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Character.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "char", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setChar", c);
    assertEquals("setChar", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Character.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "char", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());
  }

  @Test
  public void testDbl()
      throws IllegalArgumentException,
          SecurityException,
          IllegalAccessException,
          NoSuchFieldException {
    PredicateInfoImpl pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getDbl", Double.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Double.class));

    assertEquals("getDbl", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Double.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "dbl", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setDbl", Double.class);
    assertEquals("setDbl", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Double.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "dbl", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeDbl", null);
    assertEquals("removeDbl", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertNull(pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "dbl", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    final Class<?> c = (Class<?>) Double.class.getField("TYPE").get(null);

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getDbl", c);
    assertEquals("getDbl", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Double.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "dbl", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setDbl", c);
    assertEquals("setDbl", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Double.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "dbl", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());
  }

  @Test
  public void testEntity() {
    PredicateInfoImpl pi =
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("getEnt", TestInterface.class);
    final ObjectHandler handler = new EntityHandler(manager, TestInterface.class);

    assertEquals("getEnt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(TestInterface.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "ent", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setEnt", TestInterface.class);
    assertEquals("setEnt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(TestInterface.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "ent", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeEnt", null);
    assertEquals("removeEnt", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertNull(pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "ent", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());
  }

  @Test
  public void testFlt()
      throws IllegalArgumentException,
          SecurityException,
          IllegalAccessException,
          NoSuchFieldException {
    PredicateInfoImpl pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getFlt", Float.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Float.class));

    assertEquals("getFlt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Float.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "flt", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setFlt", Float.class);
    assertEquals("setFlt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Float.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "flt", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeFlt", null);
    assertEquals("removeFlt", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertNull(pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "flt", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    final Class<?> c = (Class<?>) Float.class.getField("TYPE").get(null);

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getFlt", c);
    assertEquals("getFlt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Float.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "flt", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setFlt", c);
    assertEquals("setFlt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Float.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "flt", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());
  }

  @Test
  public void testInt()
      throws IllegalArgumentException,
          SecurityException,
          IllegalAccessException,
          NoSuchFieldException {

    PredicateInfoImpl pi =
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("getInt", Integer.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Integer.class));

    assertEquals("getInt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Integer.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "int", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setInt", Integer.class);
    assertEquals("setInt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Integer.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "int", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeInt", null);
    assertEquals("removeInt", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertNull(pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "int", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    final Class<?> c = (Class<?>) Integer.class.getField("TYPE").get(null);

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getInt", c);
    assertEquals("getInt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Integer.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "int", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setInt", c);
    assertEquals("setInt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Integer.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "int", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());
  }

  @Test
  public void testLng()
      throws IllegalArgumentException,
          SecurityException,
          IllegalAccessException,
          NoSuchFieldException {
    PredicateInfoImpl pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getLng", Long.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Long.class));

    assertEquals("getLng", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Long.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "lng", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setLng", Long.class);
    assertEquals("setLng", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Long.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "lng", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeLng", null);
    assertEquals("removeLng", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertNull(pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "lng", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    final Class<?> c = (Class<?>) Long.class.getField("TYPE").get(null);

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getLng", c);
    assertEquals("getLng", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Long.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "lng", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setLng", c);
    assertEquals("setLng", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Long.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "lng", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());
  }

  @Test
  public void testRdf() {
    PredicateInfoImpl pi =
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("getRDF", RDFNode.class);
    final ObjectHandler handler = new ResourceHandler();

    assertEquals("getRDF", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "rDF", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setRDF", RDFNode.class);
    assertEquals("setRDF", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "rDF", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeRDF", null);
    assertEquals("removeRDF", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertNull(pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "rDF", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());
  }

  @Test
  public void testStr() {
    PredicateInfoImpl pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getStr", String.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(String.class));

    assertEquals("getStr", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "str", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setStr", String.class);
    assertEquals("setStr", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "str", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeStr", null);
    assertEquals("removeStr", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertNull(pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "str", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());
  }

  @Test
  public void testURI() {
    PredicateInfoImpl pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getU", RDFNode.class);

    final ObjectHandler uriHandler = new UriHandler();
    final ObjectHandler rdfHandler = new ResourceHandler();

    assertEquals("getU", pi.getMethodName());
    assertEquals(rdfHandler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setU", String.class);
    assertEquals("setU", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setU", RDFNode.class);
    assertEquals("setU", pi.getMethodName());
    assertEquals(rdfHandler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeU", null);
    assertEquals("removeU", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertNull(pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getU2", String.class);
    assertEquals("getU2", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());
  }
}
