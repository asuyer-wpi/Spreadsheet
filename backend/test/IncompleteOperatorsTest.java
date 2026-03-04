/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.And;
import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Expression.IncompleteAnd;
import spreadsheet.Model.Expression.Terminal;

public class IncompleteOperatorsTest {

  @Test
  public void incompleteAnd() {
    // TRUE &&
    IncompleteAnd i = new IncompleteAnd(new Terminal(new CellValue(true)));
    assertEquals("TRUE &&", i.toString());
    Expression completed = i.complete(new Terminal(new CellValue(true)));
    assertInstanceOf(And.class, completed);
    assertTrue(completed.evaluate().isTruthy());
  }

  // Error cases

  @Test
  public void incompleteAndError() {
    // TRUE &&
    IncompleteAnd i = new IncompleteAnd(new Terminal(new CellValue(true)));
    assertThrows(RuntimeException.class, () -> i.complete());
    assertThrows(RuntimeException.class, () -> i.complete(
        new Terminal(new CellValue(true)),
        new Terminal(new CellValue(false))));
  }

}
