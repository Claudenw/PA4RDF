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
import org.xenei.jena.entities.EntityManager;
import org.xenei.jena.entities.EntityManagerFactory;
import org.xenei.jena.entities.testing.iface.TwoValueSimpleInterface;

public class EntityHandlerTest implements HandlerTestInterface {
  EntityHandler handler;
  EntityManager em;
  RDFNode node;
  TwoValueSimpleInterface instance;

  @BeforeEach
  public void setup() throws Exception {
    em = EntityManagerFactory.getEntityManager();
    handler = new EntityHandler(em, TwoValueSimpleInterface.class);
    node = ResourceFactory.createResource();
    instance = em.read(node, TwoValueSimpleInterface.class);
  }

  @Override
  @Test
  public void testCreateRDFNode() {
    final RDFNode n = handler.createRDFNode(instance);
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
    assertFalse(handler.isEmpty(instance));
  }

  @Override
  @Test
  public void testParseObject() {
    final Object o = handler.parseObject(node);
    assertNotNull(o);
    assertTrue(o instanceof TwoValueSimpleInterface);
    final TwoValueSimpleInterface a2 = (TwoValueSimpleInterface) o;
    assertEquals(instance, a2);
  }
}
