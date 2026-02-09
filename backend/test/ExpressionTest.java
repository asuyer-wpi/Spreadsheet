/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.Terminal;
import spreadsheet.Model.Expression.Addition;
import spreadsheet.Model.Expression.Subtraction;
import spreadsheet.Model.Expression.Multiplication;
import spreadsheet.Model.Expression.Division;

/**
 * Tests for evaluating an {@code Expression} tree constructed manually
 */
public class ExpressionTest {

  @Test
  public void terminalNodeTest() {
    Terminal t = new Terminal(new CellValue(2.5));
    CellValue result = t.evaluate();
    assertTrue(result.isDouble());

    Double val = result.asDouble();
    assertNotNull(val);
    assertEquals(2.5, val.doubleValue());
  }

  @Test
  public void additionNodeTest() {
    // 2.5 + 5.5
    Terminal t1 = new Terminal(new CellValue(2.5));
    Terminal t2 = new Terminal(new CellValue(5.5));
    Addition a = new Addition(t1, t2);
    Double result = a.evaluate().asDouble();
    assertNotNull(result);
    assertEquals(8, result.doubleValue());
  }

  @Test
  public void subtractionNodeTest() {
    // 2.5 - 5.5
    Terminal t1 = new Terminal(new CellValue(2.5));
    Terminal t2 = new Terminal(new CellValue(5.5));
    Subtraction a = new Subtraction(t1, t2);
    Double result = a.evaluate().asDouble();
    assertNotNull(result);
    assertEquals(-3, result.doubleValue());
  }

  @Test
  public void multiplicationNodeTest() {
    // 2 * 5
    Terminal t1 = new Terminal(new CellValue(2));
    Terminal t2 = new Terminal(new CellValue(5));
    Multiplication a = new Multiplication(t1, t2);
    Double result = a.evaluate().asDouble();
    assertNotNull(result);
    assertEquals(10, result.doubleValue());
  }

  @Test
  public void divisionNodeTest() {
    // 6 / 2
    Terminal t1 = new Terminal(new CellValue(6));
    Terminal t2 = new Terminal(new CellValue(2));
    Division a = new Division(t1, t2);
    Double result = a.evaluate().asDouble();
    assertNotNull(result);
    assertEquals(3, result.doubleValue());
  }

  @Test
  public void nestedOperationTest1() {
    // (1 + 2) * 3
    Terminal t1 = new Terminal(new CellValue(1));
    Terminal t2 = new Terminal(new CellValue(2));
    Terminal t3 = new Terminal(new CellValue(3));
    Addition a = new Addition(t1, t2);
    Multiplication m = new Multiplication(a, t3);
    Double result = m.evaluate().asDouble();
    assertNotNull(result);
    assertEquals(9, result.doubleValue());
  }

  @Test
  public void nestedOperationTest2() {
    // (1 + (2 - 3)) * 4
    Terminal t1 = new Terminal(new CellValue(1));
    Terminal t2 = new Terminal(new CellValue(2));
    Terminal t3 = new Terminal(new CellValue(3));
    Terminal t4 = new Terminal(new CellValue(4));
    Subtraction s = new Subtraction(t2, t3);
    Addition a = new Addition(t1, s);
    Multiplication m = new Multiplication(a, t4);
    Double result = m.evaluate().asDouble();
    assertNotNull(result);
    assertEquals(0, result.doubleValue());
  }

  @Test
  public void nestedOperationTest3() {
    // 1 + (4 / (5 - 3))
    Terminal t1 = new Terminal(new CellValue(1));
    Terminal t2 = new Terminal(new CellValue(4));
    Terminal t3 = new Terminal(new CellValue(5));
    Terminal t4 = new Terminal(new CellValue(3));
    Subtraction s = new Subtraction(t3, t4);
    Division d = new Division(t2, s);
    Addition a = new Addition(t1, d);
    Double result = a.evaluate().asDouble();
    assertNotNull(result);
    assertEquals(3, result.doubleValue());
  }

  @Test
  public void nestedOperationTest4() {
    // (3 * 4) - (2 * 5)
    Terminal t1 = new Terminal(new CellValue(3));
    Terminal t2 = new Terminal(new CellValue(4));
    Terminal t3 = new Terminal(new CellValue(2));
    Terminal t4 = new Terminal(new CellValue(5));
    Multiplication m1 = new Multiplication(t1, t2);
    Multiplication m2 = new Multiplication(t3, t4);
    Subtraction s = new Subtraction(m1, m2);
    Double result = s.evaluate().asDouble();
    assertNotNull(result);
    assertEquals(2, result.doubleValue());
  }

  @Test
  public void nestedOperationTest5() {
    // (2 + 4) / (3 * 4)
    Terminal t1 = new Terminal(new CellValue(2));
    Terminal t2 = new Terminal(new CellValue(4));
    Terminal t3 = new Terminal(new CellValue(3));
    Terminal t4 = new Terminal(new CellValue(4));
    Addition a = new Addition(t1, t2);
    Multiplication m = new Multiplication(t3, t4);
    Division d = new Division(a, m);
    Double result = d.evaluate().asDouble();
    assertNotNull(result);
    assertEquals(0.5, result.doubleValue());
  }

}
