package org.xenei.jena.entities.impl.parser;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.lang.reflect.Method;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.xenei.jena.entities.PredicateInfo;
import org.xenei.jena.entities.impl.ActionType;

public abstract class AbstractCollectionTest extends BaseAbstractParserTest {

  protected AbstractCollectionTest(final Class<?> classUnderTest) {
    super(classUnderTest);
  }

  @Test
  public void testCollectionGetter() throws Exception {
    final Method m = classUnderTest.getMethod("getX");
    final PredicateInfo pi = parser.parse(m);
    assertNotNull(pi, "getX not parsed");
    assertEquals(ActionType.GETTER, pi.getActionType());
    assertEquals(pi.getMethodName(), "getX");
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/x", pi.getUriString());
    assertEquals(List.class, pi.getValueClass());
  }

  @Test
  public void testCollectionHas() throws Exception {
    final Method m = classUnderTest.getMethod("hasX", String.class);
    final PredicateInfo pi = parser.parse(m);
    assertNotNull(pi, "hasX not parsed");
    assertEquals(ActionType.EXISTENTIAL, pi.getActionType());
    assertEquals("hasX", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/x", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());
  }

  @Test
  public void testCollectionRemove() throws Exception {
    final Method m = classUnderTest.getMethod("removeX", String.class);
    final PredicateInfo pi = parser.parse(m);
    assertNotNull(pi, "removeX not parsed");
    assertEquals(ActionType.REMOVER, pi.getActionType());
    assertEquals("removeX", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/x", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());
  }

  @Test
  public void testCollectionSetter() throws Exception {
    final Method m = classUnderTest.getMethod("addX", String.class);
    PredicateInfo pi = parser.parse(m);
    assertNotNull(pi, "addX not parsed");
    assertEquals(ActionType.SETTER, pi.getActionType());
    assertEquals("addX", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/x", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());

    pi = subjectInfo.getPredicateInfo(classUnderTest.getMethod("getX"));
    assertNotNull(pi, "getX not parsed");
    assertEquals(ActionType.GETTER, pi.getActionType());
    assertEquals("getX", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/x", pi.getUriString());
    assertEquals(List.class, pi.getValueClass());

    pi = subjectInfo.getPredicateInfo(classUnderTest.getMethod("hasX", String.class));
    assertNotNull(pi, "hasX not parsed");
    assertEquals(ActionType.EXISTENTIAL, pi.getActionType());
    assertEquals("hasX", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/x", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());

    pi = subjectInfo.getPredicateInfo(classUnderTest.getMethod("removeX", String.class));
    assertNotNull(pi, "removeX not parsed");
    assertEquals(ActionType.REMOVER, pi.getActionType());
    assertEquals("removeX", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/x", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());
  }
}
