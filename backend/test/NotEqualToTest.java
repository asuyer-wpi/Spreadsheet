/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.NotEqualTo;
import spreadsheet.Model.Expression.Terminal;

public class NotEqualToTest {

  @Test
  public void notEqualNumbers() {
    NotEqualTo l = new NotEqualTo(
        new Terminal(new CellValue(5)),
        new Terminal(new CellValue(4)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertTrue(evaluated.isTruthy());
  }

  @Test
  public void equalNumbers() {
    NotEqualTo l = new NotEqualTo(
        new Terminal(new CellValue(5)),
        new Terminal(new CellValue(5)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertFalse(evaluated.isTruthy());
  }

  @Test
  public void notEqualBooleans() {
    NotEqualTo l = new NotEqualTo(
        new Terminal(new CellValue(true)),
        new Terminal(new CellValue(false)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertTrue(evaluated.isTruthy());
  }

  @Test
  public void notEqualToString() {
    NotEqualTo l = new NotEqualTo(
        new Terminal(new CellValue(3)),
        new Terminal(new CellValue(98)));
    assertEquals("3 != 98", l.toString());
  }


  @Test
  public void equalIntAndDouble() {
    NotEqualTo l = new NotEqualTo(
        new Terminal(new CellValue(5)),
        new Terminal(new CellValue(5.0)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertFalse(evaluated.isTruthy());
  }

  @Test
  public void equalDoubleAndDouble() {
    NotEqualTo l = new NotEqualTo(
        new Terminal(new CellValue(5.0)),
        new Terminal(new CellValue(5.0)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertFalse(evaluated.isTruthy());
  }
}
