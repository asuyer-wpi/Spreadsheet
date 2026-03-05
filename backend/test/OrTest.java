/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.Or;
import spreadsheet.Model.Expression.Terminal;

public class OrTest {

  @Test
  public void trueOrTrue() {
    Or l = new Or(
        new Terminal(new CellValue(true)),
        new Terminal(new CellValue(true)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertTrue(evaluated.isTruthy());
  }

  @Test
  public void trueOrFalse() {
    Or l = new Or(
        new Terminal(new CellValue(true)),
        new Terminal(new CellValue(false)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertTrue(evaluated.isTruthy());
  }

  @Test
  public void falseOrTrue() {
    Or l = new Or(
        new Terminal(new CellValue(false)),
        new Terminal(new CellValue(true)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertTrue(evaluated.isTruthy());
  }

  @Test
  public void falseOrFalse() {
    Or l = new Or(
        new Terminal(new CellValue(false)),
        new Terminal(new CellValue(false)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertFalse(evaluated.isTruthy());
  }

  @Test
  public void orToString() {
    Or l = new Or(
        new Terminal(new CellValue(true)),
        new Terminal(new CellValue(false)));
    assertEquals("TRUE || FALSE", l.toString());
  }

}
