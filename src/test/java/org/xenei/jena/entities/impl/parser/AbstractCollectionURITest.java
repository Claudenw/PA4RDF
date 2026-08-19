package org.xenei.jena.entities.impl.parser;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.lang.reflect.Method;
import java.util.List;
import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.util.iterator.ExtendedIterator;
import org.junit.jupiter.api.Test;
import org.xenei.jena.entities.impl.ActionType;
import org.xenei.jena.entities.impl.PredicateInfoImpl;
import org.xenei.jena.entities.impl.handlers.ResourceHandler;
import org.xenei.jena.entities.impl.handlers.UriHandler;

public abstract class AbstractCollectionURITest extends BaseAbstractParserTest {

  protected AbstractCollectionURITest(final Class<?> classUnderTest) {
    super(classUnderTest);
  }

  @Test
  public void testStandardGetter() throws Exception {
    final Method m = classUnderTest.getMethod("getU");
    final PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);
    assertNotNull(pi, "getU not parsed");
    assertEquals(ResourceHandler.class, pi.getObjectHandler().getClass());
    assertEquals(ActionType.GETTER, pi.getActionType());
    assertEquals("getU", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u", pi.getUriString());
    assertEquals(List.class, pi.getValueClass());
  }

  @Test
  public void testStandardGetter2() throws Exception {
    final Method m = classUnderTest.getMethod("getU2");
    final PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);
    assertNotNull(pi, "getU2 not parsed");
    assertEquals(ResourceHandler.class, pi.getObjectHandler().getClass());
    assertEquals(ActionType.GETTER, pi.getActionType());
    assertEquals("getU2", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u2", pi.getUriString());
    assertEquals(ExtendedIterator.class, pi.getValueClass());
  }

  @Test
  public void testStandardHas() throws Exception {
    final Method m = classUnderTest.getMethod("hasU", String.class);
    final PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);
    assertNotNull(pi, "hasU not parsed");
    assertEquals(UriHandler.class, pi.getObjectHandler().getClass());
    assertEquals(ActionType.EXISTENTIAL, pi.getActionType());
    assertEquals("hasU", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());
  }

  @Test
  public void testStandardHas2() throws Exception {
    final Method m = classUnderTest.getMethod("hasU2", String.class);
    final PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);
    assertNotNull(pi, "hasU2 not parsed");
    assertEquals(UriHandler.class, pi.getObjectHandler().getClass());
    assertEquals(ActionType.EXISTENTIAL, pi.getActionType());
    assertEquals("hasU2", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u2", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());
  }

  @Test
  public void testStandardRemove() throws Exception {
    final Method m = classUnderTest.getMethod("removeU", String.class);
    final PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);
    assertNotNull(pi, "removeU not parsed");
    assertEquals(UriHandler.class, pi.getObjectHandler().getClass());
    assertEquals(ActionType.REMOVER, pi.getActionType());
    assertEquals("removeU", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());
  }

  @Test
  public void testStandardRemove2() throws Exception {
    final Method m = classUnderTest.getMethod("removeU2", String.class);
    final PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);
    assertNotNull(pi, "removeU2 not parsed");
    assertEquals(UriHandler.class, pi.getObjectHandler().getClass());
    assertEquals(ActionType.REMOVER, pi.getActionType());
    assertEquals("removeU2", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u2", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());
  }

  @Test
  public void testStandardSetter() throws Exception {
    final Method m = classUnderTest.getMethod("addU", String.class);
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);
    assertNotNull(pi, "addU( String ) not parsed");
    assertEquals(UriHandler.class, pi.getObjectHandler().getClass());
    assertEquals(ActionType.SETTER, pi.getActionType());
    assertEquals("addU", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u", pi.getUriString());
    assertEquals(UriHandler.class, pi.getObjectHandler().getClass());
    assertEquals(String.class, pi.getValueClass());

    pi =
        (PredicateInfoImpl)
            subjectInfo.getPredicateInfo(classUnderTest.getMethod("addU", RDFNode.class));
    assertNotNull(pi, "addU( RDFNode ) not parsed");
    assertEquals(ActionType.SETTER, pi.getActionType());
    assertEquals("addU", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u", pi.getUriString());
    assertEquals(RDFNode.class, pi.getValueClass());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo(classUnderTest.getMethod("getU"));
    assertNotNull(pi, "getU not parsed");
    assertEquals(ResourceHandler.class, pi.getObjectHandler().getClass());
    assertEquals(ActionType.GETTER, pi.getActionType());
    assertEquals("getU", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u", pi.getUriString());
    assertEquals(List.class, pi.getValueClass());

    pi =
        (PredicateInfoImpl)
            subjectInfo.getPredicateInfo(classUnderTest.getMethod("hasU", String.class));
    assertNotNull(pi, "hasU not parsed");
    assertEquals(UriHandler.class, pi.getObjectHandler().getClass());
    assertEquals(ActionType.EXISTENTIAL, pi.getActionType());
    assertEquals("hasU", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());

    pi =
        (PredicateInfoImpl)
            subjectInfo.getPredicateInfo(classUnderTest.getMethod("removeU", String.class));
    assertNotNull(pi, "removeU not parsed");
    assertEquals(UriHandler.class, pi.getObjectHandler().getClass());
    assertEquals(ActionType.REMOVER, pi.getActionType());
    assertEquals("removeU", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());
  }

  @Test
  public void testStandardSetter2() throws Exception {
    final Method m = classUnderTest.getMethod("addU2", RDFNode.class);
    PredicateInfoImpl pi = (PredicateInfoImpl) parser.parse(m);

    assertNotNull(pi, "addU2( RDFNode ) not parsed");
    assertEquals(ResourceHandler.class, pi.getObjectHandler().getClass());
    assertEquals(ActionType.SETTER, pi.getActionType());
    assertEquals("addU2", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u2", pi.getUriString());
    assertEquals(ResourceHandler.class, pi.getObjectHandler().getClass());
    assertEquals(RDFNode.class, pi.getValueClass());

    pi =
        (PredicateInfoImpl)
            subjectInfo.getPredicateInfo(classUnderTest.getMethod("addU2", String.class));
    assertNotNull(pi, "addU2( String ) not parsed");
    assertEquals(ActionType.SETTER, pi.getActionType());
    assertEquals("addU2", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u2", pi.getUriString());
    assertEquals(UriHandler.class, pi.getObjectHandler().getClass());
    assertEquals(String.class, pi.getValueClass());

    pi = (PredicateInfoImpl) subjectInfo.getPredicateInfo(classUnderTest.getMethod("getU2"));
    assertNotNull(pi, "getU2 not parsed");
    assertEquals(ActionType.GETTER, pi.getActionType());
    assertEquals(ResourceHandler.class, pi.getObjectHandler().getClass());
    assertEquals("getU2", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u2", pi.getUriString());
    assertEquals(ResourceHandler.class, pi.getObjectHandler().getClass());
    assertEquals(ExtendedIterator.class, pi.getValueClass());

    pi =
        (PredicateInfoImpl)
            subjectInfo.getPredicateInfo(classUnderTest.getMethod("hasU2", String.class));
    assertNotNull(pi, "hasU2 not parsed");
    assertEquals(UriHandler.class, pi.getObjectHandler().getClass());
    assertEquals(ActionType.EXISTENTIAL, pi.getActionType());
    assertEquals("hasU2", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u2", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());

    pi =
        (PredicateInfoImpl)
            subjectInfo.getPredicateInfo(classUnderTest.getMethod("removeU2", RDFNode.class));
    assertNotNull(pi, "removeU2( RDFNode ) not parsed");
    assertEquals(ResourceHandler.class, pi.getObjectHandler().getClass());
    assertEquals(ActionType.REMOVER, pi.getActionType());
    assertEquals("removeU2", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u2", pi.getUriString());
    assertEquals(RDFNode.class, pi.getValueClass());

    pi =
        (PredicateInfoImpl)
            subjectInfo.getPredicateInfo(classUnderTest.getMethod("removeU2", String.class));
    assertNotNull(pi, "removeU2( String ) not parsed");
    assertEquals(UriHandler.class, pi.getObjectHandler().getClass());
    assertEquals(ActionType.REMOVER, pi.getActionType());
    assertEquals("removeU2", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u2", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());
  }
}
