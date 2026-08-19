package org.xenei.jena.entities.impl.manager;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.jena.datatypes.TypeMapper;
import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.util.iterator.ExtendedIterator;
import org.junit.jupiter.api.Test;
import org.xenei.jena.entities.impl.ObjectHandler;
import org.xenei.jena.entities.impl.PredicateInfoImpl;
import org.xenei.jena.entities.impl.handlers.EntityHandler;
import org.xenei.jena.entities.impl.handlers.LiteralHandler;
import org.xenei.jena.entities.impl.handlers.ResourceHandler;
import org.xenei.jena.entities.impl.handlers.UriHandler;
import org.xenei.jena.entities.testing.iface.TestInterface;

public abstract class AbstractMultiValueTest extends BaseAbstractManagerTest {

  protected AbstractMultiValueTest(final Class<?> classUnderTest) {
    super(classUnderTest);
  }

  @Test
  public void testBoolean()
      throws SecurityException,
          NoSuchFieldException,
          IllegalArgumentException,
          IllegalAccessException {

    PredicateInfoImpl pi =
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("addBool", Boolean.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Boolean.class));
    assertEquals(handler, pi.getObjectHandler());
    assertEquals("addBool", pi.getMethodName());
    assertEquals(Boolean.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "bool", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeBool", Boolean.class);

    assertEquals(handler, pi.getObjectHandler());
    assertEquals("removeBool", pi.getMethodName());
    assertEquals(Boolean.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "bool", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    final Class<?> c = (Class<?>) Boolean.class.getField("TYPE").get(null);

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("addBool", c);

    assertEquals(handler, pi.getObjectHandler());
    assertEquals("addBool", pi.getMethodName());
    assertEquals(Boolean.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "bool", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeBool", c);

    assertEquals(handler, pi.getObjectHandler());
    assertEquals("removeBool", pi.getMethodName());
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
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("getChar", ExtendedIterator.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Character.class));
    assertEquals("getChar", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(ExtendedIterator.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "char", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("addChar", Character.class);
    assertEquals("addChar", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Character.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "char", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeChar", Character.class);
    assertEquals("removeChar", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Character.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "char", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("hasChar", Character.class);
    assertEquals("hasChar", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Character.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "char", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    final Class<?> c = (Class<?>) Character.class.getField("TYPE").get(null);

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("addChar", c);
    assertEquals("addChar", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Character.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "char", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeChar", c);
    assertEquals("removeChar", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Character.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "char", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("hasChar", c);
    assertEquals("hasChar", pi.getMethodName());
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
    PredicateInfoImpl pi =
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("getDbl", ExtendedIterator.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Double.class));
    assertEquals("getDbl", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(ExtendedIterator.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "dbl", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("addDbl", Double.class);
    assertEquals("addDbl", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Double.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "dbl", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeDbl", Double.class);
    assertEquals("removeDbl", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Double.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "dbl", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("hasDbl", Double.class);
    assertEquals("hasDbl", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Double.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "dbl", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    final Class<?> c = (Class<?>) Double.class.getField("TYPE").get(null);

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("addDbl", c);
    assertEquals("addDbl", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Double.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "dbl", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeDbl", c);
    assertEquals("removeDbl", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Double.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "dbl", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("hasDbl", c);
    assertEquals("hasDbl", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Double.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "dbl", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());
  }

  @Test
  public void testEntity() {
    PredicateInfoImpl pi =
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("getEnt", ExtendedIterator.class);
    assertEquals("getEnt", pi.getMethodName());
    final ObjectHandler handler = new EntityHandler(manager, TestInterface.class);

    assertEquals(handler, pi.getObjectHandler());
    assertEquals(ExtendedIterator.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "ent", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("addEnt", TestInterface.class);
    assertEquals("addEnt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(TestInterface.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "ent", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeEnt", TestInterface.class);
    assertEquals("removeEnt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(TestInterface.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "ent", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("hasEnt", TestInterface.class);
    assertEquals("hasEnt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(TestInterface.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "ent", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());
  }

  @Test
  public void testFlt()
      throws IllegalArgumentException,
          SecurityException,
          IllegalAccessException,
          NoSuchFieldException {

    PredicateInfoImpl pi =
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("getFlt", ExtendedIterator.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Float.class));

    assertEquals("getFlt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(ExtendedIterator.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "flt", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("addFlt", Float.class);
    assertEquals("addFlt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Float.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "flt", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeFlt", Float.class);
    assertEquals("removeFlt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Float.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "flt", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("hasFlt", Float.class);
    assertEquals("hasFlt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Float.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "flt", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    final Class<?> c = (Class<?>) Float.class.getField("TYPE").get(null);

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("addFlt", c);
    assertEquals("addFlt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Float.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "flt", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeFlt", c);
    assertEquals("removeFlt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Float.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "flt", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("hasFlt", c);
    assertEquals("hasFlt", pi.getMethodName());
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
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("getInt", ExtendedIterator.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Integer.class));

    assertEquals("getInt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(ExtendedIterator.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "int", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("addInt", Integer.class);
    assertEquals("addInt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Integer.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "int", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeInt", Integer.class);
    assertEquals("removeInt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Integer.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "int", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("hasInt", Integer.class);
    assertEquals("hasInt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Integer.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "int", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    final Class<?> c = (Class<?>) Integer.class.getField("TYPE").get(null);

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("addInt", c);
    assertEquals("addInt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Integer.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "int", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeInt", c);
    assertEquals("removeInt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Integer.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "int", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("hasInt", c);
    assertEquals("hasInt", pi.getMethodName());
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
    PredicateInfoImpl pi =
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("getLng", ExtendedIterator.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Long.class));

    assertEquals("getLng", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(ExtendedIterator.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "lng", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("addLng", Long.class);
    assertEquals("addLng", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Long.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "lng", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeLng", Long.class);
    assertEquals("removeLng", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Long.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "lng", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("hasLng", Long.class);
    assertEquals("hasLng", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Long.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "lng", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    final Class<?> c = (Class<?>) Long.class.getField("TYPE").get(null);

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("addLng", c);
    assertEquals("addLng", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Long.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "lng", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeLng", c);
    assertEquals("removeLng", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Long.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "lng", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("hasLng", c);
    assertEquals("hasLng", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Long.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "lng", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());
  }

  @Test
  public void testRdf() {
    PredicateInfoImpl pi =
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("getRDF", ExtendedIterator.class);
    final ObjectHandler handler = new ResourceHandler();

    assertEquals("getRDF", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(ExtendedIterator.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "rDF", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("addRDF", RDFNode.class);
    assertEquals("addRDF", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "rDF", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeRDF", RDFNode.class);
    assertEquals("removeRDF", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "rDF", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("hasRDF", RDFNode.class);
    assertEquals("hasRDF", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "rDF", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());
  }

  @Test
  public void testStr() {
    PredicateInfoImpl pi =
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("getStr", ExtendedIterator.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(String.class));

    assertEquals("getStr", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(ExtendedIterator.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "str", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("addStr", String.class);
    assertEquals("addStr", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "str", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeStr", String.class);
    assertEquals("removeStr", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "str", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("hasStr", String.class);
    assertEquals("hasStr", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "str", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());
  }

  @Test
  public void testURI() {
    PredicateInfoImpl pi =
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("getU", ExtendedIterator.class);
    final ObjectHandler resHandler = new ResourceHandler();
    final ObjectHandler uriHandler = new UriHandler();

    assertEquals("getU", pi.getMethodName());
    assertEquals(resHandler, pi.getObjectHandler());
    assertEquals(ExtendedIterator.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("addU", String.class);
    assertEquals("addU", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("addU", RDFNode.class);
    assertEquals("addU", pi.getMethodName());
    assertEquals(resHandler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeU", RDFNode.class);
    assertEquals("removeU", pi.getMethodName());
    assertEquals(resHandler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeU", String.class);
    assertEquals("removeU", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("hasU", String.class);
    assertEquals("hasU", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("hasU", RDFNode.class);
    assertEquals("hasU", pi.getMethodName());
    assertEquals(resHandler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getU2", ExtendedIterator.class);
    assertEquals("getU2", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(ExtendedIterator.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());
  }

  @Test
  public void testURIOrdering() {
    PredicateInfoImpl pi =
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("getU3", ExtendedIterator.class);
    final ObjectHandler resHandler = new ResourceHandler();
    final ObjectHandler uriHandler = new UriHandler();

    assertEquals("getU3", pi.getMethodName());
    assertEquals(resHandler, pi.getObjectHandler());
    assertEquals(ExtendedIterator.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u3", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("addU3", String.class);
    assertEquals("addU3", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u3", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("addU3", RDFNode.class);
    assertEquals("addU3", pi.getMethodName());
    assertEquals(resHandler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u3", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeU3", RDFNode.class);
    assertEquals("removeU3", pi.getMethodName());
    assertEquals(resHandler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u3", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("removeU3", String.class);
    assertEquals("removeU3", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u3", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("hasU3", String.class);
    assertEquals("hasU3", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u3", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("hasU3", RDFNode.class);
    assertEquals("hasU3", pi.getMethodName());
    assertEquals(resHandler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u3", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getU4", ExtendedIterator.class);
    assertEquals("getU4", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(ExtendedIterator.class, pi.getValueClass());
    assertEquals(BaseAbstractManagerTest.NS + "u3", pi.getUriString());
    assertEquals(BaseAbstractManagerTest.NS, pi.getNamespace());
  }
}
