package org.xenei.jena.entities.impl.handlers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.jena.datatypes.xsd.XSDDatatype;
import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.rdf.model.ResourceFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ResourceHandlerTest implements HandlerTestInterface {
  ResourceHandler handler;
  RDFNode node;
  Integer instance;

  @BeforeEach
  public void setup() {
    handler = new ResourceHandler();
    node = ResourceFactory.createResource();
    instance = 5;
  }

  @Override
  @Test
  public void testCreateRDFNode() {
    final RDFNode n = handler.createRDFNode(node);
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
    assertTrue(handler.isEmpty("foo"));
    assertTrue(handler.isEmpty(""));
    assertTrue(handler.isEmpty(" "));
    assertTrue(handler.isEmpty(ResourceFactory.createResource("")));
    assertTrue(handler.isEmpty(ResourceFactory.createResource(" ")));
    assertFalse(handler.isEmpty(ResourceFactory.createResource()));
    assertTrue(handler.isEmpty(ResourceFactory.createTypedLiteral("", XSDDatatype.XSDstring)));
    assertTrue(handler.isEmpty(ResourceFactory.createTypedLiteral(" ", XSDDatatype.XSDstring)));
  }

  @Override
  @Test
  public void testParseObject() {
    final Object o = handler.parseObject(node);
    assertNotNull(o);
    assertEquals(node, o);
  }
}
