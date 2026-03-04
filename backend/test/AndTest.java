/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.And;
import spreadsheet.Model.Expression.Terminal;

public class AndTest {

  @Test
  public void trueAndTrue() {
    And l = new And(
        new Terminal(new CellValue(true)),
        new Terminal(new CellValue(true)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertTrue(evaluated.isTruthy());
  }

  @Test
  public void trueAndFalse() {
    And l = new And(
        new Terminal(new CellValue(true)),
        new Terminal(new CellValue(false)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertFalse(evaluated.isTruthy());
  }

  @Test
  public void falseAndTrue() {
    And l = new And(
        new Terminal(new CellValue(false)),
        new Terminal(new CellValue(true)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertFalse(evaluated.isTruthy());
  }

  @Test
  public void falseAndFalse() {
    And l = new And(
        new Terminal(new CellValue(false)),
        new Terminal(new CellValue(false)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertFalse(evaluated.isTruthy());
  }

  @Test
  public void andToString() {
    And l = new And(
        new Terminal(new CellValue(true)),
        new Terminal(new CellValue(false)));
    assertEquals("TRUE && FALSE", l.toString());
  }
}
