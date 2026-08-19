package org.xenei.jena.entities.impl.parser;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.lang.reflect.Method;
import org.junit.jupiter.api.Test;
import org.xenei.jena.entities.PredicateInfo;
import org.xenei.jena.entities.impl.ActionType;
import org.xenei.jena.entities.testing.impl.SimpleInterfaceImpl;

public class SimpleInterfaceImplTest extends AbstractSimpleTest {
  public SimpleInterfaceImplTest() {
    super(SimpleInterfaceImpl.class);
  }

  @Test
  public void testPostExec() throws Exception {
    final Method m = classUnderTest.getMethod("getX");
    final PredicateInfo pi = parser.parse(m);
    assertNotNull(pi, "getX not parsed");
    assertEquals(ActionType.GETTER, pi.getActionType());
    assertEquals("getX", pi.getMethodName());
    assertEquals("http://example.com/", pi.getNamespace());
    assertEquals("http://example.com/x", pi.getUriString());
    assertEquals(String.class, pi.getValueClass());
    assertFalse(pi.getPostExec().isEmpty());
  }
}
