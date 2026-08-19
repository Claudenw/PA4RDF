package org.xenei.jena.entities.testing.abst;

import org.xenei.jena.entities.annotations.Predicate;
import org.xenei.jena.entities.annotations.Subject;

@Subject(namespace = "http://example.com/")
public abstract class AbstractEntity {
  public abstract String getX();

  public String getY() {
    return "Y";
  }

  @Predicate
  public abstract void setX(String x);
}
