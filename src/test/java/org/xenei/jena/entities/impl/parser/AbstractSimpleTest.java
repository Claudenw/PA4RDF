package org.xenei.jena.entities.impl.parser;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.lang.reflect.Method;
import org.junit.jupiter.api.Test;
import org.xenei.jena.entities.PredicateInfo;
import org.xenei.jena.entities.impl.ActionType;

public abstract class AbstractSimpleTest extends BaseAbstractParserTest {

  protected AbstractSimpleTest(final Class<?> classUnderTest) {
    super(classUnderTest);
  }

  @Test
  public void testStandardGetter() throws Exception {
    final Method m = classUnderTest.getMethod("getX");
    final PredicateInfo pi = parser.parse(m);
    assertNotNull(pi, "getX not parsed");
    assertEquals(ActionType.GETTER, pi.getActionType());
    assertEquals("getX", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/x", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());
  }

  @Test
  public void testStandardHas() throws Exception {
    final Method m = classUnderTest.getMethod("hasX");
    final PredicateInfo pi = parser.parse(m);
    assertNotNull(pi, "hasX not parsed");
    assertEquals(ActionType.EXISTENTIAL, pi.getActionType());
    assertEquals("hasX", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/x", pi.getUriString());
    assertEquals(boolean.class, pi.getValueClass());
  }

  @Test
  public void testStandardRemove() throws Exception {
    final Method m = classUnderTest.getMethod("removeX");
    final PredicateInfo pi = parser.parse(m);
    assertNotNull(pi, "removeX not parsed");
    assertEquals(ActionType.REMOVER, pi.getActionType());
    assertEquals("removeX", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/x", pi.getUriString());
    assertEquals(null, pi.getValueClass());
  }

  @Test
  public void testStandardSetter() throws Exception {
    final Method m = classUnderTest.getMethod("setX", String.class);
    PredicateInfo pi = parser.parse(m);
    assertNotNull(pi, "setX not parsed");
    assertEquals(ActionType.SETTER, pi.getActionType());
    assertEquals("setX", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/x", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());

    pi = subjectInfo.getPredicateInfo(classUnderTest.getMethod("getX"));
    assertNotNull(pi, "getX not parsed");
    assertEquals(ActionType.GETTER, pi.getActionType());
    assertEquals("getX", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/x", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());

    pi = subjectInfo.getPredicateInfo(classUnderTest.getMethod("hasX"));
    assertNotNull(pi, "hasX not parsed");
    assertEquals(ActionType.EXISTENTIAL, pi.getActionType());
    assertEquals("hasX", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/x", pi.getUriString());
    assertEquals(boolean.class, pi.getValueClass());

    pi = subjectInfo.getPredicateInfo(classUnderTest.getMethod("removeX"));
    assertNotNull(pi, "removeX not parsed");
    assertEquals(ActionType.REMOVER, pi.getActionType());
    assertEquals("removeX", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/x", pi.getUriString());
    assertEquals(null, pi.getValueClass());
  }
}
