/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.LessThan;
import spreadsheet.Model.Expression.Terminal;

public class LessThanTest {

  @Test
  public void lessNumbers() {
    LessThan l = new LessThan(
        new Terminal(new CellValue(4)),
        new Terminal(new CellValue(5)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertTrue(evaluated.isTruthy());
  }

  @Test
  public void notLessNumbers() {
    LessThan l = new LessThan(
        new Terminal(new CellValue(6)),
        new Terminal(new CellValue(5)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertFalse(evaluated.isTruthy());
  }

  @Test
  public void equalNumbers() {
    LessThan l = new LessThan(
        new Terminal(new CellValue(5)),
        new Terminal(new CellValue(5)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertFalse(evaluated.isTruthy());
  }

  @Test
  public void orToString() {
    LessThan l = new LessThan(
        new Terminal(new CellValue(3)),
        new Terminal(new CellValue(98)));
    assertEquals("3 < 98", l.toString());
  }
}
