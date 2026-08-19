package org.xenei.jena.entities.impl.parser;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.lang.reflect.Method;
import org.apache.jena.rdf.model.RDFNode;
import org.junit.jupiter.api.Test;
import org.xenei.jena.entities.PredicateInfo;
import org.xenei.jena.entities.impl.ActionType;
import org.xenei.jena.entities.impl.PredicateInfoImpl;
import org.xenei.jena.entities.impl.handlers.ResourceHandler;
import org.xenei.jena.entities.impl.handlers.UriHandler;

public abstract class AbstractSimpleURITest extends BaseAbstractParserTest {
  protected AbstractSimpleURITest(final Class<?> classUnderTest) {
    super(classUnderTest);
  }

  @Test
  public void testStandardGetter() throws Exception {
    final Method m = classUnderTest.getMethod("getU");
    final PredicateInfo pi = parser.parse(m);
    assertNotNull(pi, "getU not parsed");
    assertEquals(ActionType.GETTER, pi.getActionType());
    assertEquals("getU", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u", pi.getUriString());
    assertEquals(RDFNode.class, pi.getValueClass());
  }

  @Test
  public void testStandardHas() throws Exception {
    final Method m = classUnderTest.getMethod("hasU");
    final PredicateInfo pi = parser.parse(m);
    assertNotNull(pi, "hasU not parsed");
    assertEquals(ActionType.EXISTENTIAL, pi.getActionType());
    assertEquals("hasU", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u", pi.getUriString());
    assertEquals(boolean.class, pi.getValueClass());
  }

  @Test
  public void testStandardRemove() throws Exception {
    final Method m = classUnderTest.getMethod("removeU");
    final PredicateInfo pi = parser.parse(m);
    assertNotNull(pi, "removeU not parsed");
    assertEquals(ActionType.REMOVER, pi.getActionType());
    assertEquals("removeU", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u", pi.getUriString());
    assertEquals(null, pi.getValueClass());
  }

  @Test
  public void testStandardSetter() throws Exception {
    final Method m = classUnderTest.getMethod("setU", String.class);
    PredicateInfo pi = parser.parse(m);
    assertNotNull(pi, "setU( String ) not parsed");
    assertEquals(ActionType.SETTER, pi.getActionType());
    assertEquals("setU", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u", pi.getUriString());
    assertEquals(UriHandler.class, ((PredicateInfoImpl) pi).getObjectHandler().getClass());
    assertEquals(String.class, pi.getValueClass());

    pi = subjectInfo.getPredicateInfo(classUnderTest.getMethod("setU", RDFNode.class));
    assertNotNull(pi, "setU( RDFNode ) not parsed");
    assertEquals(ActionType.SETTER, pi.getActionType());
    assertEquals("setU", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u", pi.getUriString());
    assertEquals(RDFNode.class, pi.getValueClass());

    pi = subjectInfo.getPredicateInfo(classUnderTest.getMethod("getU"));
    assertNotNull(pi, "getU not parsed");
    assertEquals(ActionType.GETTER, pi.getActionType());
    assertEquals("getU", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u", pi.getUriString());
    assertEquals(ResourceHandler.class, ((PredicateInfoImpl) pi).getObjectHandler().getClass());
    assertEquals(RDFNode.class, pi.getValueClass());

    pi = subjectInfo.getPredicateInfo(classUnderTest.getMethod("hasU"));
    assertNotNull(pi, "hasU not parsed");
    assertEquals(ActionType.EXISTENTIAL, pi.getActionType());
    assertEquals("hasU", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u", pi.getUriString());
    assertEquals(boolean.class, pi.getValueClass());

    pi = subjectInfo.getPredicateInfo(classUnderTest.getMethod("removeU"));
    assertNotNull(pi, "removeU not parsed");
    assertEquals(ActionType.REMOVER, pi.getActionType());
    assertEquals("removeU", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/u", pi.getUriString());
    assertEquals(null, pi.getValueClass());
  }
}
