package org.xenei.jena.entities.impl.parser;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.lang.reflect.Method;
import org.apache.jena.datatypes.TypeMapper;
import org.apache.jena.rdf.model.RDFNode;
import org.junit.jupiter.api.Test;
import org.xenei.jena.entities.EntityManagerFactory;
import org.xenei.jena.entities.impl.ObjectHandler;
import org.xenei.jena.entities.impl.PredicateInfoImpl;
import org.xenei.jena.entities.impl.handlers.EntityHandler;
import org.xenei.jena.entities.impl.handlers.LiteralHandler;
import org.xenei.jena.entities.impl.handlers.ResourceHandler;
import org.xenei.jena.entities.impl.handlers.UriHandler;
import org.xenei.jena.entities.impl.handlers.VoidHandler;
import org.xenei.jena.entities.testing.iface.TestInterface;

public abstract class AbstractSingleValueObjectTest extends BaseAbstractParserTest {

  private static String NS = "http://localhost/test#";

  protected AbstractSingleValueObjectTest(final Class<?> classUnderTest) {
    super(classUnderTest);
  }

  @Test
  public void testBoolean() throws Exception {
    Method m = classUnderTest.getMethod("isBool");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);

    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Boolean.class));

    assertEquals("isBool", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Boolean.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "bool", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("setBool", Boolean.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("setBool", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Boolean.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "bool", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeBool");
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeBool", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertEquals(null, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "bool", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());
  }

  @Test
  public void testChar() throws Exception {
    Method m = classUnderTest.getMethod("getChar");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);

    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Character.class));

    assertEquals("getChar", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Character.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "char", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("setChar", Character.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("setChar", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Character.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "char", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeChar");
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeChar", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertEquals(null, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "char", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());
  }

  @Test
  public void testDbl() throws Exception {
    Method m = classUnderTest.getMethod("getDbl");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);

    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Double.class));

    assertEquals("getDbl", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Double.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "dbl", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("setDbl", Double.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("setDbl", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Double.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "dbl", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeDbl");
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeDbl", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertEquals(null, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "dbl", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());
  }

  @Test
  public void testEntity() throws Exception {
    Method m = classUnderTest.getMethod("getEnt");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);

    final ObjectHandler handler =
        new EntityHandler(EntityManagerFactory.getEntityManager(), TestInterface.class);

    assertEquals("getEnt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(TestInterface.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "ent", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("setEnt", TestInterface.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("setEnt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(TestInterface.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "ent", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeEnt");
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeEnt", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertEquals(null, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "ent", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());
  }

  @Test
  public void testFlt() throws Exception {
    Method m = classUnderTest.getMethod("getFlt");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Float.class));

    assertEquals("getFlt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Float.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "flt", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("setFlt", Float.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("setFlt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Float.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "flt", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeFlt");
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeFlt", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertEquals(null, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "flt", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());
  }

  @Test
  public void testInt() throws Exception {

    Method m = classUnderTest.getMethod("getInt");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Integer.class));

    assertEquals("getInt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Integer.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "int", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("setInt", Integer.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("setInt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Integer.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "int", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeInt");
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeInt", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertEquals(null, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "int", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());
  }

  @Test
  public void testLng() throws Exception {
    Method m = classUnderTest.getMethod("getLng");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Long.class));

    assertEquals("getLng", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Long.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "lng", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("setLng", Long.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("setLng", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Long.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "lng", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeLng");
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeLng", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertEquals(null, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "lng", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());
  }

  @Test
  public void testRdf() throws Exception {
    Method m = classUnderTest.getMethod("getRDF");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);
    final ObjectHandler handler = new ResourceHandler();

    assertEquals("getRDF", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "rDF", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("setRDF", RDFNode.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("setRDF", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "rDF", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeRDF");
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeRDF", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertEquals(null, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "rDF", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());
  }

  @Test
  public void testStr() throws Exception {
    Method m = classUnderTest.getMethod("getStr");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(String.class));

    assertEquals("getStr", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "str", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("setStr", String.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("setStr", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "str", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeStr");
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeStr", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertEquals(null, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "str", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());
  }

  @Test
  public void testURI() throws Exception {
    Method m = classUnderTest.getMethod("getU");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);

    final ObjectHandler uriHandler = new UriHandler();
    final ObjectHandler rdfHandler = new ResourceHandler();

    assertEquals("getU", pi.getMethodName());
    assertEquals(rdfHandler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "u", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("setU", String.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("setU", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "u", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("setU", RDFNode.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("setU", pi.getMethodName());
    assertEquals(rdfHandler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "u", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeU");
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeU", pi.getMethodName());
    assertEquals(new VoidHandler(), pi.getObjectHandler());
    assertEquals(null, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "u", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("getU2");
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("getU2", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(AbstractSingleValueObjectTest.NS + "u", pi.getUriString());
    assertEquals(AbstractSingleValueObjectTest.NS, pi.getNamespace());
  }
}
