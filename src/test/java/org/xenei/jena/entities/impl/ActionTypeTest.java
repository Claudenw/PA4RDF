package org.xenei.jena.entities.impl;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ActionTypeTest {

  @BeforeEach
  public void setUp() throws Exception {}

  @AfterEach
  public void tearDown() throws Exception {}

  @Test
  public void testExistentialTypes() {
    final ActionType type = ActionType.parse("hasX");
    assertSame(type, ActionType.EXISTENTIAL, "hasX should be EXISTENTIAL");
  }

  @Test
  public void testGetterTypes() {
    ActionType type = ActionType.parse("getX");
    assertTrue(type == ActionType.GETTER, "Should be GETTER");
    type = ActionType.parse("getIs");
    assertTrue(type == ActionType.GETTER, "Should be GETTER");
  }

  @Test
  public void testRemoverTypes() {
    final ActionType type = ActionType.parse("removeX");
    assertTrue(type == ActionType.REMOVER, "hasX should be REMOVER");
  }

  @Test
  public void testSetterTypes() {
    ActionType type = ActionType.parse("setX");
    assertTrue(type == ActionType.SETTER, "setX should be SETTER");
    type = ActionType.parse("addX");
    assertTrue(type == ActionType.SETTER, "addX should be SETTER");
  }
}
