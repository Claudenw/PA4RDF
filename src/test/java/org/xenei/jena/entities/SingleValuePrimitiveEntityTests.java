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
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Resource;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.xenei.jena.entities.testing.abst.SingleValuePrimitiveTestClass;

public class SingleValuePrimitiveEntityTests {

  private SingleValuePrimitiveTestClass tc;
  private Model model;

  @BeforeEach
  public void setup() throws Exception {
    model = ModelFactory.createDefaultModel();
    final Resource r = model.createResource("http://localhost/SingleValuePrimitiveEntityTests");
    final EntityManager manager = EntityManagerFactory.getEntityManager();
    tc = manager.read(r, SingleValuePrimitiveTestClass.class);
  }

  @AfterEach
  public void teardown() {
    model.close();
  }

  @Test
  public void testBoolean() {
    tc.setBool(true);
    assertTrue(tc.isBool());
    tc.setBool(false);
    assertTrue(!tc.isBool());
    tc.setBool(Boolean.TRUE);
    assertTrue(tc.isBool());
    tc.setBool(Boolean.FALSE);
    assertTrue(!tc.isBool());
    tc.removeBool();
    try {
      tc.isBool();
      fail("Should have thrown NullPointerException");
    } catch (final NullPointerException e) {
      // expected
    }
  }

  @Test
  public void testChar() {
    final char c = 'a';
    final Character cc = Character.valueOf(c);
    tc.setChar(c);
    assertEquals(cc, Character.valueOf(tc.getChar()));
    tc.setChar('x');
    assertTrue(!cc.equals(tc.getChar()));
    tc.setChar(cc);
    assertEquals(cc, Character.valueOf(tc.getChar()));
    tc.removeChar();
    try {
      tc.getChar();
      fail("Should have thrown NullPointerException");
    } catch (final NullPointerException e) {
      // expected
    }
  }

  @Test
  public void testDbl() {
    final double c = 3.14;
    final Double cc = Double.valueOf(c);
    tc.setDbl(c);
    assertEquals(cc, Double.valueOf(tc.getDbl()));
    tc.setDbl(0.0);
    assertTrue(!cc.equals(tc.getDbl()));
    tc.setDbl(cc);
    assertEquals(cc, Double.valueOf(tc.getDbl()));
    tc.removeDbl();
    try {
      tc.getDbl();
      fail("Should have thrown NullPointerException");
    } catch (final NullPointerException e) {
      // expected
    }
    ;
  }

  @Test
  public void testFlt() {
    final float c = 3.14F;
    final Float cc = Float.valueOf(c);
    tc.setFlt(c);
    assertEquals(cc, Float.valueOf(tc.getFlt()));
    tc.setFlt(0.0F);
    assertTrue(!cc.equals(tc.getFlt()));
    tc.setFlt(cc);
    assertEquals(cc, Float.valueOf(tc.getFlt()));
    tc.removeFlt();
    try {
      tc.getFlt();
      fail("Should have thrown NullPointerException");
    } catch (final NullPointerException e) {
      // expected
    }
    ;
  }

  @Test
  public void testInt() {
    final int c = 3;
    final Integer cc = Integer.valueOf(c);
    tc.setInt(c);
    assertEquals(cc, Integer.valueOf(tc.getInt()));
    tc.setInt(0);
    assertTrue(!cc.equals(tc.getInt()));
    tc.setInt(cc);
    assertEquals(cc, Integer.valueOf(tc.getInt()));
    tc.removeInt();
    try {
      tc.getInt();
      fail("Should have thrown NullPointerException");
    } catch (final NullPointerException e) {
      // expected
    }
    ;
  }

  @Test
  public void testLng() {
    final long c = 3;
    final Long cc = Long.valueOf(c);
    tc.setLng(c);
    assertEquals(cc, Long.valueOf(tc.getLng()));
    tc.setLng(0L);
    assertTrue(!cc.equals(tc.getLng()));
    tc.setLng(cc);
    assertEquals(cc, Long.valueOf(tc.getLng()));
    tc.removeLng();
    try {
      tc.getLng();
      fail("Should have thrown NullPointerException");
    } catch (final NullPointerException e) {
      // expected
    }
    ;
  }
}
