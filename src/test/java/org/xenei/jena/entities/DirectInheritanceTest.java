package org.xenei.jena.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.fail;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Resource;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.xenei.jena.entities.testing.bad.UnannotatedInterface;
import org.xenei.jena.entities.testing.iface.TwoValueSimpleInterface;

public class DirectInheritanceTest {
  private Model m;
  private final EntityManager manager = EntityManagerFactory.getEntityManager();
  private TwoValueSimpleInterface theInstance;
  private Resource r;

  @BeforeEach
  public void setup() throws MissingAnnotation {
    // PropertyConfigurator.configure("./src/test/resources/log4j.properties");
    m = ModelFactory.createDefaultModel();
    r = m.createResource("http://localhost/DirectInheritanceTest");
    theInstance = manager.read(r, TwoValueSimpleInterface.class);
  }

  @Test
  public void testEmptyIsNull() {
    theInstance.setZ("foo");
    assertNotNull(theInstance.getZ());
    assertEquals("foo", theInstance.getZ());

    theInstance.setZ("");
    assertNull(theInstance.getZ());
  }

  @Test
  public void testNullMethods() {
    try {
      manager.read(r, UnannotatedInterface.class);
      fail("Should have thrown MissingAnnotation");
    } catch (final MissingAnnotation e) {
      // expected
    }
  }

  /*
   * @Test
   * public void testResourceAncestorMethods()
   * {
   *
   * assertEquals(r.getModel(), theInstance.getModel());
   *
   * }
   *
   * @Test
   * public void testResourceMethods()
   * {
   * assertEquals(r.getURI(), theInstance.getURI());
   * }
   */
}
