/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.Abs;
import spreadsheet.Model.Expression.CellReference;
import spreadsheet.Model.Expression.Decrement;
import spreadsheet.Model.Expression.Increment;
import spreadsheet.Model.Expression.Max;
import spreadsheet.Model.Expression.Multiplication;
import spreadsheet.Model.Expression.Neg;
import spreadsheet.Model.Expression.Terminal;

public class UnaryOperatorsTest {

  // Increment operator

  @Test
  public void incrementOnConstant() {
    Terminal n1 = new Terminal(new CellValue(5));
    Increment u = new Increment(n1);
    CellValue evaluated = u.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(6, evaluated.asDouble());
  }

  @Test
  public void incrementOnArithmeticOperation() {
    // ++(10 * 3)
    Multiplication m = new Multiplication(
        new Terminal(new CellValue(10)), new Terminal(new CellValue(3)));
    Increment u = new Increment(m);
    CellValue evaluated = u.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(31, evaluated.asDouble());
  }

  @Test
  public void incrementOnAggregateOperation() {
    // ++(MAX(1, 2, 3))
    Max m = new Max(
        new Terminal(new CellValue(1)),
        new Terminal(new CellValue(2)),
        new Terminal(new CellValue(3)));
    Increment u = new Increment(m);
    CellValue evaluated = u.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(4, evaluated.asDouble());
  }

  @Test
  public void incrementToString() {
    Terminal n1 = new Terminal(new CellValue(5));
    Increment u = new Increment(n1);
    assertEquals("++5", u.toString());
  }

  // Decrement operator

  @Test
  public void decrementOnConstant() {
    Terminal n1 = new Terminal(new CellValue(5));
    Decrement u = new Decrement(n1);
    CellValue evaluated = u.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(4, evaluated.asDouble());
  }

  @Test
  public void decrementOnArithmeticOperation() {
    // --(10 * 3)
    Multiplication m = new Multiplication(
        new Terminal(new CellValue(10)), new Terminal(new CellValue(3)));
    Decrement u = new Decrement(m);
    CellValue evaluated = u.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(29, evaluated.asDouble());
  }

  @Test
  public void decrementOnAggregateOperation() {
    // --MAX(1, 2, 3)
    Max m = new Max(
        new Terminal(new CellValue(1)),
        new Terminal(new CellValue(2)),
        new Terminal(new CellValue(3)));
    Decrement u = new Decrement(m);
    CellValue evaluated = u.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(2, evaluated.asDouble());
  }

  @Test
  public void decrementToString() {
    Terminal n1 = new Terminal(new CellValue(5));
    Decrement u = new Decrement(n1);
    assertEquals("--5", u.toString());
  }

  // Negation operator

  @Test
  public void negOnConstant() {
    Terminal n1 = new Terminal(new CellValue(5));
    Neg u = new Neg(n1);
    CellValue evaluated = u.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(-5, evaluated.asDouble());
  }

  @Test
  public void negOnArithmeticOperation() {
    // NEG(10 * 3)
    Multiplication m = new Multiplication(
        new Terminal(new CellValue(10)), new Terminal(new CellValue(3)));
    Neg u = new Neg(m);
    CellValue evaluated = u.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(-30, evaluated.asDouble());
  }

  @Test
  public void negOnAggregateOperation() {
    // NEG(MAX(1, 2, 3))
    Max m = new Max(
        new Terminal(new CellValue(1)),
        new Terminal(new CellValue(2)),
        new Terminal(new CellValue(3)));
    Neg u = new Neg(m);
    CellValue evaluated = u.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(-3, evaluated.asDouble());
  }

  @Test
  public void negToString() {
    Terminal n1 = new Terminal(new CellValue(5));
    Neg u = new Neg(n1);
    assertEquals("NEG(5)", u.toString());
  }

  // Abs operator

  @Test
  public void absOnConstant() {
    Terminal n1 = new Terminal(new CellValue(5));
    Abs u = new Abs(n1);
    CellValue evaluated = u.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(5, evaluated.asDouble());
  }

  @Test
  public void absOnNegativeConstant() {
    Terminal n1 = new Terminal(new CellValue(-5));
    Abs u = new Abs(n1);
    CellValue evaluated = u.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(5, evaluated.asDouble());
  }

  @Test
  public void absOnArithmeticOperation() {
    // ABS(10 * -3)
    Multiplication m = new Multiplication(
        new Terminal(new CellValue(10)), new Terminal(new CellValue(-3)));
    Abs u = new Abs(m);
    CellValue evaluated = u.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(30, evaluated.asDouble());
  }

  @Test
  public void absOnAggregateOperation() {
    // ABS(MAX(1, 2, 3))
    Max m = new Max(
        new Terminal(new CellValue(1)),
        new Terminal(new CellValue(2)),
        new Terminal(new CellValue(3)));
    Abs u = new Abs(m);
    CellValue evaluated = u.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(3, evaluated.asDouble());
  }

  @Test
  public void absToString() {
    Terminal n1 = new Terminal(new CellValue(5));
    Abs u = new Abs(n1);
    assertEquals("ABS(5)", u.toString());
  }

  @Test
  public void incrementToStringAdvanced() {
    // Aggregate operands are not wrapped in parentheis
    // ++MAX(1, 2, 3)
    Max m = new Max(
        new Terminal(new CellValue(1)),
        new Terminal(new CellValue(2)),
        new Terminal(new CellValue(3)));
    Increment u = new Increment(m);
    assertEquals("++" + m.toString(), u.toString());

    // Arithmetic operands are wrapped in parenthesis
    // --(10 * -3)
    Multiplication mul = new Multiplication(
        new Terminal(new CellValue(10)), new Terminal(new CellValue(-3)));
    Increment u2 = new Increment(mul);
    assertEquals("++(" + mul.toString() + ")", u2.toString());
  }

  @Test
  public void decrementToStringAdvanced() {
    // Aggregate operands are not wrapped in parentheis
    // --MAX(1, 2, 3)
    Max m = new Max(
        new Terminal(new CellValue(1)),
        new Terminal(new CellValue(2)),
        new Terminal(new CellValue(3)));
    Decrement u = new Decrement(m);
    assertEquals("--" + m.toString(), u.toString());

    // Arithmetic operands are wrapped in parenthesis
    // --(10 * -3)
    Multiplication mul = new Multiplication(
        new Terminal(new CellValue(10)), new Terminal(new CellValue(-3)));
    Decrement u2 = new Decrement(mul);
    assertEquals("--(" + mul.toString() + ")", u2.toString());
  }

  // Error tests

  @Test
  public void incrementOnCellGroup() {
    CellReference r = new CellReference("A1:B4");
    Increment u = new Increment(r);
    assertThrows(RuntimeException.class, () -> u.evaluate());
  }

  @Test
  public void decrementOnCellGroup() {
    CellReference r = new CellReference("A1:B4");
    Decrement u = new Decrement(r);
    assertThrows(RuntimeException.class, () -> u.evaluate());
  }

  @Test
  public void negOnCellGroup() {
    CellReference r = new CellReference("A1:B4");
    Neg u = new Neg(r);
    assertThrows(RuntimeException.class, () -> u.evaluate());
  }

  @Test
  public void absOnCellGroup() {
    CellReference r = new CellReference("A1:B4");
    Abs u = new Abs(r);
    assertThrows(RuntimeException.class, () -> u.evaluate());
  }

}
