package org.xenei.jena.entities.impl.handlers;

import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.rdf.model.ResourceFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class VoidHandlerTest implements HandlerTestInterface
{
	VoidHandler handler;
	RDFNode node;
	Integer instance;

	@BeforeEach
	public void setup()
	{
		handler = new VoidHandler();
		node = ResourceFactory.createPlainLiteral("5");
		instance = 5;
	}

	@Override
	@Test
	public void testCreateRDFNode()
	{
		final RDFNode n = handler.createRDFNode(Integer.valueOf(5));
		assertNull(n);
	}
	
	@Override
	public void testCreateRDFNode_Null() {
		final RDFNode n = handler.createRDFNode( null );
		assertNull(n);
	}

	@Override
	@Test
	public void testIsEmpty()
	{
		assertTrue(handler.isEmpty(null));
		assertTrue(handler.isEmpty(instance));
		assertTrue(handler.isEmpty(""));
		assertTrue(handler.isEmpty(" "));
		assertTrue(handler.isEmpty("foo"));

	}

	@Override
	@Test
	public void testParseObject()
	{
		final Object o = handler.parseObject(node);
		assertNull(o);
	}
}
