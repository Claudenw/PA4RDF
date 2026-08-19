package org.xenei.jena.entities.impl.handlers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.jena.datatypes.xsd.XSDDatatype;
import org.apache.jena.rdf.model.Literal;
import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.rdf.model.ResourceFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LiteralHandlerTest implements HandlerTestInterface {
  LiteralHandler handler;
  RDFNode node;
  Integer instance;

  @BeforeEach
  public void setup() {
    handler = new LiteralHandler(XSDDatatype.XSDinteger);
    node = ResourceFactory.createPlainLiteral("5");
    instance = 5;
  }

  @Override
  @Test
  public void testCreateRDFNode() {
    final RDFNode n = handler.createRDFNode(Integer.valueOf(5));
    assertNotNull(n);
    final Literal l = ResourceFactory.createTypedLiteral("5", XSDDatatype.XSDinteger);
    assertEquals(l, n);
  }

  @Override
  @Test
  public void testIsEmpty() {
    assertTrue(handler.isEmpty(null));
    assertFalse(handler.isEmpty(instance));
    handler = new LiteralHandler(XSDDatatype.XSDstring);
    assertTrue(handler.isEmpty(null));
    assertTrue(handler.isEmpty(""));
    assertTrue(handler.isEmpty(" "));
    assertFalse(handler.isEmpty(instance));
    assertFalse(handler.isEmpty("foo"));
  }

  @Override
  @Test
  public void testParseObject() {
    final Object o = handler.parseObject(node);
    assertNotNull(o);
    assertTrue(o instanceof Integer);
    final Integer a2 = (Integer) o;
    assertEquals(instance, a2);
  }

  @Override
  public void testCreateRDFNode_Null() {
    final RDFNode n = handler.createRDFNode(null);
    assertNull(n);
  }
}
