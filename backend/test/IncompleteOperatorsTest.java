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
import spreadsheet.Model.Expression.IncompleteNot;
import spreadsheet.Model.Expression.IncompleteOr;
import spreadsheet.Model.Expression.Not;
import spreadsheet.Model.Expression.Or;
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

  @Test
  public void incompleteOr() {
    // FALSE || 
    IncompleteOr i = new IncompleteOr(new Terminal(new CellValue(false)));
    assertEquals("FALSE ||", i.toString());
    Expression completed = i.complete(new Terminal(new CellValue(true)));
    assertInstanceOf(Or.class, completed);
    assertTrue(completed.evaluate().isTruthy());
  }

  @Test
  public void incompleteNot() {
    // !
    IncompleteNot i = new IncompleteNot();
    assertEquals("!", i.toString());
    Expression completed = i.complete(new Terminal(new CellValue(true)));
    assertInstanceOf(Not.class, completed);
    assertFalse(completed.evaluate().isTruthy());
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

  @Test
  public void incompleteOrError() {
    // FALSE ||
    IncompleteOr i = new IncompleteOr(new Terminal(new CellValue(false)));
    assertThrows(RuntimeException.class, () -> i.complete());
    assertThrows(RuntimeException.class, () -> i.complete(
        new Terminal(new CellValue(true)),
        new Terminal(new CellValue(false))));
  }

  @Test
  public void incompleteNotError() {
    // !
    IncompleteNot i = new IncompleteNot();
    assertThrows(RuntimeException.class, () -> i.complete());
    assertThrows(RuntimeException.class, () -> i.complete(
        new Terminal(new CellValue(true)),
        new Terminal(new CellValue(false))));
  }

}
