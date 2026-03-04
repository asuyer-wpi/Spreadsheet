/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.EqualTo;
import spreadsheet.Model.Expression.Terminal;

public class EqualToTest {

  @Test
  public void equalNumbers() {
    EqualTo l = new EqualTo(
        new Terminal(new CellValue(5)),
        new Terminal(new CellValue(5)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertTrue(evaluated.isTruthy());
  }

  @Test
  public void notEqualNumbers() {
    EqualTo l = new EqualTo(
        new Terminal(new CellValue(5)),
        new Terminal(new CellValue(4)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertFalse(evaluated.isTruthy());
  }

  @Test
  public void equalBooleans() {
    EqualTo l = new EqualTo(
        new Terminal(new CellValue(false)),
        new Terminal(new CellValue(false)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertTrue(evaluated.isTruthy());
  }

  @Test
  public void equalToString() {
    EqualTo l = new EqualTo(
        new Terminal(new CellValue(3)),
        new Terminal(new CellValue(98)));
    assertEquals("3 == 98", l.toString());
  }

  @Test
  public void equalIntAndDouble() {
    EqualTo l = new EqualTo(
        new Terminal(new CellValue(5)),
        new Terminal(new CellValue(5.0)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertTrue(evaluated.isTruthy());
  }

  @Test
  public void equalDoubleAndDouble() {
    EqualTo l = new EqualTo(
        new Terminal(new CellValue(5.0)),
        new Terminal(new CellValue(5.0)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertTrue(evaluated.isTruthy());
  }

  @Test
  public void numberAndBoolean() {
    EqualTo l = new EqualTo(
        new Terminal(new CellValue(4)),
        new Terminal(new CellValue(true)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertTrue(evaluated.isTruthy());
  }

}
