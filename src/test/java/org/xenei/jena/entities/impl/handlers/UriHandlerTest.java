package org.xenei.jena.entities.impl.handlers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.rdf.model.ResourceFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UriHandlerTest implements HandlerTestInterface {
  UriHandler handler;
  RDFNode node;
  Integer instance;

  @BeforeEach
  public void setup() {
    handler = new UriHandler();
    node = ResourceFactory.createResource("http://example.com");
    instance = 5;
  }

  @Override
  @Test
  public void testCreateRDFNode() {
    final RDFNode n = handler.createRDFNode("http://example.com");
    assertNotNull(n);
    assertEquals(node, n);
  }

  @Override
  public void testCreateRDFNode_Null() {
    final RDFNode n = handler.createRDFNode(null);
    assertNull(n);
  }

  @Override
  @Test
  public void testIsEmpty() {
    assertTrue(handler.isEmpty(null));
    assertFalse(handler.isEmpty(node));
    assertTrue(handler.isEmpty(""));
    assertTrue(handler.isEmpty(" "));
    assertFalse(handler.isEmpty("foo"));
  }

  @Override
  @Test
  public void testParseObject() {
    final Object o = handler.parseObject(node);
    assertNotNull(o);
    assertEquals("http://example.com", o);
  }
}
