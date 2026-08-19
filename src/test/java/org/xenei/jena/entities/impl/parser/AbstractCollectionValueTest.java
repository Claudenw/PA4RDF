package org.xenei.jena.entities.impl.parser;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Queue;
import java.util.Set;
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
import org.xenei.jena.entities.testing.iface.TestInterface;

public abstract class AbstractCollectionValueTest extends BaseAbstractParserTest {

  private static final String NS = "http://localhost/test#";

  protected AbstractCollectionValueTest(final Class<?> classUnderTest) {
    super(classUnderTest);
  }

  @Test
  public void testBoolean() throws Exception {

    Method m = classUnderTest.getMethod("addBool", Boolean.class);
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);

    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Boolean.class));
    assertEquals(handler, pi.getObjectHandler());
    assertEquals("addBool", pi.getMethodName());
    assertEquals(Boolean.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "bool", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeBool", Boolean.class);
    pi = (PredicateInfoImpl) parser.parse(m);

    assertEquals(handler, pi.getObjectHandler());
    assertEquals("removeBool", pi.getMethodName());
    assertEquals(Boolean.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "bool", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());
  }

  @Test
  public void testChar() throws Exception {
    Method m = classUnderTest.getMethod("getChar");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);

    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Character.class));
    assertEquals("getChar", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(List.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "char", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("addChar", Character.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("addChar", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Character.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "char", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeChar", Character.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeChar", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Character.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "char", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("hasChar", Character.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("hasChar", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Character.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "char", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());
  }

  @Test
  public void testDbl() throws Exception {
    Method m = classUnderTest.getMethod("getDbl");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);

    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Double.class));
    assertEquals("getDbl", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Queue.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "dbl", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("addDbl", Double.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("addDbl", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Double.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "dbl", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeDbl", Double.class);
    pi = (PredicateInfoImpl) parser.parse(m);

    assertEquals("removeDbl", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Double.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "dbl", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("hasDbl", Double.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("hasDbl", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Double.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "dbl", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());
  }

  @Test
  public void testEntity() throws Exception {
    Method m = classUnderTest.getMethod("getEnt");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);

    assertEquals("getEnt", pi.getMethodName());
    final ObjectHandler handler =
        new EntityHandler(EntityManagerFactory.getEntityManager(), TestInterface.class);

    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Queue.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "ent", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("addEnt", TestInterface.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("addEnt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(TestInterface.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "ent", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeEnt", TestInterface.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeEnt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(TestInterface.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "ent", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("hasEnt", TestInterface.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("hasEnt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(TestInterface.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "ent", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());
  }

  @Test
  public void testFlt() throws Exception {
    Method m = classUnderTest.getMethod("getFlt");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Float.class));

    assertEquals("getFlt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Set.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "flt", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("addFlt", Float.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("addFlt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Float.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "flt", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeFlt", Float.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeFlt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Float.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "flt", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("hasFlt", Float.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("hasFlt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Float.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "flt", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());
  }

  @Test
  public void testInt() throws Exception {
    Method m = classUnderTest.getMethod("getInt");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Integer.class));

    assertEquals("getInt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Queue.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "int", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("addInt", Integer.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("addInt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Integer.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "int", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeInt", Integer.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeInt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Integer.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "int", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("hasInt", Integer.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("hasInt", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Integer.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "int", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());
  }

  @Test
  public void testLng() throws Exception {
    Method m = classUnderTest.getMethod("getLng");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(Long.class));

    assertEquals("getLng", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(List.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "lng", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("addLng", Long.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("addLng", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Long.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "lng", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeLng", Long.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeLng", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Long.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "lng", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("hasLng", Long.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("hasLng", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Long.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "lng", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());
  }

  @Test
  public void testRdf() throws Exception {
    Method m = classUnderTest.getMethod("getRDF");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);
    final ObjectHandler handler = new ResourceHandler();

    assertEquals("getRDF", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(List.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "rDF", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("addRDF", RDFNode.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("addRDF", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "rDF", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeRDF", RDFNode.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeRDF", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "rDF", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("hasRDF", RDFNode.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("hasRDF", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "rDF", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());
  }

  @Test
  public void testStr() throws Exception {
    Method m = classUnderTest.getMethod("getStr");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);
    final ObjectHandler handler =
        new LiteralHandler(TypeMapper.getInstance().getTypeByClass(String.class));

    assertEquals("getStr", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(Set.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "str", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("addStr", String.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("addStr", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "str", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeStr", String.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeStr", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "str", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("hasStr", String.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("hasStr", pi.getMethodName());
    assertEquals(handler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "str", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());
  }

  @Test
  public void testURI() throws Exception {
    Method m = classUnderTest.getMethod("getU");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);
    final ObjectHandler resHandler = new ResourceHandler();
    final ObjectHandler uriHandler = new UriHandler();

    assertEquals("getU", pi.getMethodName());
    assertEquals(resHandler, pi.getObjectHandler());
    assertEquals(Set.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "u", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("addU", String.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("addU", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "u", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("addU", RDFNode.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("addU", pi.getMethodName());
    assertEquals(resHandler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "u", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeU", RDFNode.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeU", pi.getMethodName());
    assertEquals(resHandler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "u", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeU", String.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeU", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "u", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("hasU", String.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("hasU", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "u", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("hasU", RDFNode.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("hasU", pi.getMethodName());
    assertEquals(resHandler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "u", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("getU2");
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("getU2", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(List.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "u", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());
  }

  @Test
  public void testURIOrdering() throws Exception {
    Method m = classUnderTest.getMethod("getU3");
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);
    final ObjectHandler resHandler = new ResourceHandler();
    final ObjectHandler uriHandler = new UriHandler();

    assertEquals("getU3", pi.getMethodName());
    assertEquals(resHandler, pi.getObjectHandler());
    assertEquals(Queue.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "u3", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("addU3", String.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("addU3", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "u3", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("addU3", RDFNode.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("addU3", pi.getMethodName());
    assertEquals(resHandler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "u3", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeU3", RDFNode.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeU3", pi.getMethodName());
    assertEquals(resHandler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "u3", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("removeU3", String.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("removeU3", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "u3", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("hasU3", String.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("hasU3", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(String.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "u3", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("hasU3", RDFNode.class);
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("hasU3", pi.getMethodName());
    assertEquals(resHandler, pi.getObjectHandler());
    assertEquals(RDFNode.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "u3", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());

    m = classUnderTest.getMethod("getU4");
    pi = (PredicateInfoImpl) parser.parse(m);
    assertEquals("getU4", pi.getMethodName());
    assertEquals(uriHandler, pi.getObjectHandler());
    assertEquals(Set.class, pi.getValueClass());
    assertEquals(AbstractCollectionValueTest.NS + "u3", pi.getUriString());
    assertEquals(AbstractCollectionValueTest.NS, pi.getNamespace());
  }
}
