package org.xenei.jena.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Resource;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.xenei.jena.entities.testing.abst.AbstractEntity;

public class AbstractEntityTest {
  private Model m;
  private final EntityManager manager = EntityManagerFactory.getEntityManager();
  private AbstractEntity theInstance;
  private Resource r;

  @BeforeEach
  public void setup() throws MissingAnnotation {
    // PropertyConfigurator.configure("./src/test/resources/log4j.properties");
    m = ModelFactory.createDefaultModel();
    r = m.createResource("http://localhost/DirectInheritanceTest");
    theInstance = manager.read(r, AbstractEntity.class);
  }

  @Test
  public void testConcreteMethod() {
    assertEquals("Y", theInstance.getY());
  }

  @Test
  public void testSetRetrieve() {
    String x = theInstance.getX();
    assertNull(x);
    theInstance.setX("foo");
    x = theInstance.getX();
    assertEquals("foo", theInstance.getX());
  }
}
