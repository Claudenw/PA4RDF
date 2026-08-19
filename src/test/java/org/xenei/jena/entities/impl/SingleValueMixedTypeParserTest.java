package org.xenei.jena.entities.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.jena.datatypes.TypeMapper;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.RDFNode;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.xenei.jena.entities.EntityManager;
import org.xenei.jena.entities.EntityManagerFactory;
import org.xenei.jena.entities.SubjectInfo;
import org.xenei.jena.entities.impl.handlers.LiteralHandler;
import org.xenei.jena.entities.impl.handlers.ResourceHandler;
import org.xenei.jena.entities.impl.handlers.UriHandler;
import org.xenei.jena.entities.testing.abst.SingleValueMixedTypeTestClass;

public class SingleValueMixedTypeParserTest {

  private Model model;
  private SubjectInfo subjectInfo;

  private static String namespaceStr = "http://localhost/test#";

  @BeforeEach
  public void setup() throws Exception {
    model = ModelFactory.createDefaultModel();
    final EntityManager manager = EntityManagerFactory.getEntityManager();
    manager.reset();
    manager.read(
        model.createResource("http://localhost/SingleValueEntityTests"),
        SingleValueMixedTypeTestClass.class);
    subjectInfo = manager.getSubjectInfo(SingleValueMixedTypeTestClass.class);
  }

  @AfterEach
  public void teardown() {
    model.close();
  }

  @Test
  public void testB() throws Exception {
    final Class<?> c = (Class<?>) Boolean.class.getField("TYPE").get(null);

    PredicateInfoImpl pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("isB", Boolean.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Boolean.class));
    final ObjectHandler phandler = new LiteralHandler(TypeMapper.getInstance().getTypeByClass(c));

    assertEquals("isB", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "b", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setB", Boolean.class);
    assertEquals("setB", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Boolean.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "b", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("isB", c);
    assertEquals("isB", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "b", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setB", c);
    assertEquals("setB", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Boolean.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "b", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());
  }

  @Test
  public void testBool() throws Exception {
    final Class<?> c = (Class<?>) Boolean.class.getField("TYPE").get(null);

    PredicateInfoImpl pi =
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("isBool", Boolean.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Boolean.class));

    assertEquals("isBool", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Boolean.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "bool", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setBool", Boolean.class);
    assertEquals("setBool", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "bool", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("isBool", c);
    assertEquals("isBool", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Boolean.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "bool", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setBool", c);
    assertEquals("setBool", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "bool", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());
  }

  @Test
  public void testC()
      throws IllegalArgumentException,
          SecurityException,
          IllegalAccessException,
          NoSuchFieldException {

    final Class<?> c = (Class<?>) Character.class.getField("TYPE").get(null);

    PredicateInfoImpl pi =
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("getC", Character.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Character.class));
    final ObjectHandler phandler = new LiteralHandler(TypeMapper.getInstance().getTypeByClass(c));

    assertEquals("getC", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "c", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setC", Character.class);
    assertEquals("setC", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Character.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "c", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getC", c);
    assertEquals("getC", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "c", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setC", c);
    assertEquals("setC", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Character.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "c", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());
  }

  @Test
  public void testChar()
      throws IllegalArgumentException,
          SecurityException,
          IllegalAccessException,
          NoSuchFieldException {

    final Class<?> c = (Class<?>) Character.class.getField("TYPE").get(null);

    PredicateInfoImpl pi =
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("getChar", Character.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Character.class));
    final ObjectHandler phandler = new LiteralHandler(TypeMapper.getInstance().getTypeByClass(c));

    assertEquals("getChar", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Character.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "char", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setChar", Character.class);
    assertEquals("setChar", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "char", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getChar", c);
    assertEquals("getChar", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Character.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "char", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setChar", c);
    assertEquals("setChar", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "char", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());
  }

  @Test
  public void testD()
      throws IllegalArgumentException,
          SecurityException,
          IllegalAccessException,
          NoSuchFieldException {

    final Class<?> c = (Class<?>) Double.class.getField("TYPE").get(null);

    PredicateInfoImpl pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getD", Double.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Double.class));
    final ObjectHandler phandler = new LiteralHandler(TypeMapper.getInstance().getTypeByClass(c));

    assertEquals("getD", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "d", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setD", Double.class);
    assertEquals("setD", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Double.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "d", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getD", c);
    assertEquals("getD", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "d", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setD", c);
    assertEquals("setD", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Double.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "d", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());
  }

  @Test
  public void testDbl()
      throws IllegalArgumentException,
          SecurityException,
          IllegalAccessException,
          NoSuchFieldException {

    final Class<?> c = (Class<?>) Double.class.getField("TYPE").get(null);

    PredicateInfoImpl pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getDbl", Double.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Double.class));
    final ObjectHandler phandler = new LiteralHandler(TypeMapper.getInstance().getTypeByClass(c));

    assertEquals("getDbl", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Double.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "dbl", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setDbl", Double.class);
    assertEquals("setDbl", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "dbl", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getDbl", c);
    assertEquals("getDbl", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Double.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "dbl", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setDbl", c);
    assertEquals("setDbl", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "dbl", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());
  }

  @Test
  public void testF()
      throws IllegalArgumentException,
          SecurityException,
          IllegalAccessException,
          NoSuchFieldException {

    final Class<?> c = (Class<?>) Float.class.getField("TYPE").get(null);

    PredicateInfoImpl pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getF", Float.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Float.class));
    final ObjectHandler phandler = new LiteralHandler(TypeMapper.getInstance().getTypeByClass(c));

    assertEquals("getF", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "f", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setF", Float.class);
    assertEquals("setF", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Float.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "f", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getF", c);
    assertEquals("getF", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "f", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setF", c);
    assertEquals("setF", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Float.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "f", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());
  }

  @Test
  public void testFlt()
      throws IllegalArgumentException,
          SecurityException,
          IllegalAccessException,
          NoSuchFieldException {

    final Class<?> c = (Class<?>) Float.class.getField("TYPE").get(null);

    PredicateInfoImpl pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getFlt", Float.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Float.class));
    final ObjectHandler phandler = new LiteralHandler(TypeMapper.getInstance().getTypeByClass(c));

    assertEquals("getFlt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Float.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "flt", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setFlt", Float.class);
    assertEquals("setFlt", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "flt", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getFlt", c);
    assertEquals("getFlt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Float.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "flt", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setFlt", c);
    assertEquals("setFlt", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "flt", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());
  }

  @Test
  public void testI()
      throws IllegalArgumentException,
          SecurityException,
          IllegalAccessException,
          NoSuchFieldException {

    final Class<?> c = (Class<?>) Integer.class.getField("TYPE").get(null);

    PredicateInfoImpl pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getI", Integer.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Integer.class));
    final ObjectHandler phandler = new LiteralHandler(TypeMapper.getInstance().getTypeByClass(c));

    assertEquals("getI", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "i", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setI", Integer.class);
    assertEquals("setI", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Integer.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "i", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getI", c);
    assertEquals("getI", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "i", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setI", c);
    assertEquals("setI", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Integer.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "i", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());
  }

  @Test
  public void testInt()
      throws IllegalArgumentException,
          SecurityException,
          IllegalAccessException,
          NoSuchFieldException {

    final Class<?> c = (Class<?>) Integer.class.getField("TYPE").get(null);

    PredicateInfoImpl pi =
        (PredicateInfoImpl) subjectInfo.getPredicateInfo("getInt", Integer.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Integer.class));
    final ObjectHandler phandler = new LiteralHandler(TypeMapper.getInstance().getTypeByClass(c));

    assertEquals("getInt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Integer.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "int", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setInt", Integer.class);
    assertEquals("setInt", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "int", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getInt", c);
    assertEquals("getInt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Integer.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "int", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setInt", c);
    assertEquals("setInt", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "int", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());
  }

  @Test
  public void testL()
      throws IllegalArgumentException,
          SecurityException,
          IllegalAccessException,
          NoSuchFieldException {

    final Class<?> c = (Class<?>) Long.class.getField("TYPE").get(null);

    PredicateInfoImpl pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getL", Long.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Long.class));
    final ObjectHandler phandler = new LiteralHandler(TypeMapper.getInstance().getTypeByClass(c));

    assertEquals("getL", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "l", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setL", Long.class);
    assertEquals("setL", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Long.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "l", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getL", c);
    assertEquals("getL", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "l", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setL", c);
    assertEquals("setL", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Long.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "l", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());
  }

  @Test
  public void testLng()
      throws IllegalArgumentException,
          SecurityException,
          IllegalAccessException,
          NoSuchFieldException {

    final Class<?> c = (Class<?>) Long.class.getField("TYPE").get(null);

    PredicateInfoImpl pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getLng", Long.class);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Long.class));
    final ObjectHandler phandler = new LiteralHandler(TypeMapper.getInstance().getTypeByClass(c));

    assertEquals("getLng", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Long.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "lng", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setLng", Long.class);
    assertEquals("setLng", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "lng", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getLng", c);
    assertEquals("getLng", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Long.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "lng", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setLng", c);
    assertEquals("setLng", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "lng", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());
  }

  @Test
  public void testU()
      throws IllegalArgumentException,
          SecurityException,
          IllegalAccessException,
          NoSuchFieldException {

    final Class<?> c = String.class;

    PredicateInfoImpl pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getU", RDFNode.class);
    final ObjectHandler handler = new UriHandler();
    final ResourceHandler rHandler = new ResourceHandler();

    assertEquals("getU", pi.getMethodName());
    assertEquals(rHandler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "u", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setU", String.class);
    assertEquals("setU", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(c, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "u", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());
  }

  @Test
  public void testU2()
      throws IllegalArgumentException,
          SecurityException,
          IllegalAccessException,
          NoSuchFieldException {
    PredicateInfoImpl pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("getU2", String.class);
    final ObjectHandler handler = new ResourceHandler();
    final ObjectHandler phandler = new UriHandler();

    assertEquals("getU2", pi.getMethodName());
    assertEquals(phandler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "u2", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo("setU2", RDFNode.class);
    assertEquals("setU2", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr + "u2", pi.getUriString());
    assertEquals(SingleValueMixedTypeParserTest.namespaceStr, pi.getNamespace());
  }
}
