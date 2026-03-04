/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.Not;
import spreadsheet.Model.Expression.Terminal;

public class NotTest {

  @Test
  public void notTrue() {
    Not l = new Not(new Terminal(new CellValue(true)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertFalse(evaluated.isTruthy());
  }

  @Test
  public void notFalse() {
    Not l = new Not(new Terminal(new CellValue(false)));
    CellValue evaluated = l.evaluate();
    assertTrue(evaluated.isBoolean());
    assertTrue(evaluated.isTruthy());
  }

  @Test
  public void orToString() {
    Not l = new Not(new Terminal(new CellValue(false)));
    assertEquals("!(FALSE)", l.toString());
  }

}
