/*
 * Copyright 2012, XENEI.com
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.xenei.jena.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Resource;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.xenei.jena.entities.testing.abst.SingleValueMixedTypeTestClass;

public class SingleValueMixedObjectEntityTests {

  private SingleValueMixedTypeTestClass tc;
  private Model model;

  @BeforeEach
  public void setup() throws Exception {
    final EntityManager manager = EntityManagerFactory.getEntityManager();
    model = ModelFactory.createDefaultModel();
    final Resource r = model.createResource("http://localhost/SingleValueMixedTypeEntityTests");
    tc = manager.read(r, SingleValueMixedTypeTestClass.class);
  }

  @AfterEach
  public void teardown() {
    model.close();
  }

  @Test
  public void testB() {
    tc.setB(true);
    assertTrue(tc.isB());
    tc.setB(false);
    assertTrue(!tc.isB());
    tc.setB(Boolean.TRUE);
    assertTrue(tc.isB());
    tc.setB(Boolean.FALSE);
    assertTrue(!tc.isB());
  }

  @Test
  public void testBoolean() {
    assertNull(tc.isBool());
    tc.setBool(true);
    assertTrue(tc.isBool());
    tc.setBool(false);
    assertTrue(!tc.isBool());
    tc.setBool(Boolean.TRUE);
    assertTrue(tc.isBool());
    tc.setBool(Boolean.FALSE);
    assertTrue(!tc.isBool());
  }

  @Test
  public void testC() {
    final char c = 'a';
    final Character cc = Character.valueOf(c);
    tc.setC(c);
    assertEquals(cc, Character.valueOf(tc.getC()));
    tc.setC('x');
    assertTrue(!cc.equals(tc.getC()));
    tc.setC(cc);
    assertEquals(cc, Character.valueOf(tc.getC()));
  }

  @Test
  public void testChar() {
    final char c = 'a';
    final Character cc = Character.valueOf(c);
    assertNull(tc.getChar());
    tc.setChar(c);
    assertEquals(cc, Character.valueOf(tc.getChar()));
    tc.setChar('x');
    assertTrue(!cc.equals(tc.getChar()));
    tc.setChar(cc);
    assertEquals(cc, Character.valueOf(tc.getChar()));
  }

  @Test
  public void testD() {
    final double c = 3.14;
    final Double cc = Double.valueOf(c);
    tc.setD(c);
    assertEquals(cc, Double.valueOf(tc.getD()));
    tc.setD(0.0);
    assertTrue(!cc.equals(tc.getD()));
    tc.setD(cc);
    assertEquals(cc, Double.valueOf(tc.getD()));
  }

  @Test
  public void testDbl() {
    final double c = 3.14;
    final Double cc = Double.valueOf(c);
    assertNull(tc.getDbl());
    tc.setDbl(c);
    assertEquals(cc, Double.valueOf(tc.getDbl()));
    tc.setDbl(0.0);
    assertTrue(!cc.equals(tc.getDbl()));
    tc.setDbl(cc);
    assertEquals(cc, Double.valueOf(tc.getDbl()));
  }

  @Test
  public void testF() {
    final float c = 3.14F;
    final Float cc = Float.valueOf(c);
    tc.setF(c);
    assertEquals(cc, Float.valueOf(tc.getF()));
    tc.setF(0.0F);
    assertTrue(!cc.equals(tc.getF()));
    tc.setF(cc);
    assertEquals(cc, Float.valueOf(tc.getF()));
  }

  @Test
  public void testFlt() {
    final float c = 3.14F;
    final Float cc = Float.valueOf(c);
    assertNull(tc.getFlt());
    tc.setFlt(c);
    assertEquals(cc, Float.valueOf(tc.getFlt()));
    tc.setFlt(0.0F);
    assertTrue(!cc.equals(tc.getFlt()));
    tc.setFlt(cc);
    assertEquals(cc, Float.valueOf(tc.getFlt()));
  }

  @Test
  public void testI() {
    final int c = 3;
    final Integer cc = Integer.valueOf(c);
    tc.setI(c);
    assertEquals(cc, Integer.valueOf(tc.getI()));
    tc.setI(0);
    assertTrue(!cc.equals(tc.getI()));
    tc.setI(cc);
    assertEquals(cc, Integer.valueOf(tc.getI()));
  }

  @Test
  public void testInt() {
    final int c = 3;
    final Integer cc = Integer.valueOf(c);
    assertNull(tc.getInt());
    tc.setInt(c);
    assertEquals(cc, Integer.valueOf(tc.getInt()));
    tc.setInt(0);
    assertTrue(!cc.equals(tc.getInt()));
    tc.setInt(cc);
    assertEquals(cc, Integer.valueOf(tc.getInt()));
  }

  @Test
  public void testL() {
    final long c = 3;
    final Long cc = Long.valueOf(c);
    tc.setL(c);
    assertEquals(cc, Long.valueOf(tc.getL()));
    tc.setL(0L);
    assertTrue(!cc.equals(tc.getL()));
    tc.setL(cc);
    assertEquals(cc, Long.valueOf(tc.getL()));
  }

  @Test
  public void testLng() {
    final long c = 3;
    final Long cc = Long.valueOf(c);
    assertNull(tc.getLng());
    tc.setLng(c);
    assertEquals(cc, Long.valueOf(tc.getLng()));
    tc.setLng(0L);
    assertTrue(!cc.equals(tc.getLng()));
    tc.setLng(cc);
    assertEquals(cc, Long.valueOf(tc.getLng()));
  }
}
