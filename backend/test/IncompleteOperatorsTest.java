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
import spreadsheet.Model.Expression.IncompleteEqualTo;
import spreadsheet.Model.Expression.IncompleteNotEqualTo;
import spreadsheet.Model.Expression.IncompleteGreaterThan;
import spreadsheet.Model.Expression.IncompleteGreaterThanOrEqualTo;
import spreadsheet.Model.Expression.IncompleteLessThan;
import spreadsheet.Model.Expression.IncompleteLessThanOrEqualTo;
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

  @Test
  public void incompleteEqualTo() {
    // 5 ==
    IncompleteEqualTo i = new IncompleteEqualTo(new Terminal(new CellValue(5)));
    assertEquals("5 ==", i.toString());
    Expression completed = i.complete(new Terminal(new CellValue(5)));
    assertTrue(completed.evaluate().isTruthy());
    completed = i.complete(new Terminal(new CellValue(6)));
    assertFalse(completed.evaluate().isTruthy());
  }

  @Test
  public void incompleteNotEqualTo() {
    // 5 !=
    IncompleteNotEqualTo i = new IncompleteNotEqualTo(new Terminal(new CellValue(5)));
    assertEquals("5 !=", i.toString());
    Expression completed = i.complete(new Terminal(new CellValue(6)));
    assertTrue(completed.evaluate().isTruthy());
    completed = i.complete(new Terminal(new CellValue(5)));
    assertFalse(completed.evaluate().isTruthy());
  }

  @Test
  public void incompleteLessThan() {
    // 5 <
    IncompleteLessThan i = new IncompleteLessThan(new Terminal(new CellValue(5)));
    assertEquals("5 <", i.toString());
    Expression completed = i.complete(new Terminal(new CellValue(6)));
    assertTrue(completed.evaluate().isTruthy());
    completed = i.complete(new Terminal(new CellValue(4)));
    assertFalse(completed.evaluate().isTruthy());
  }

  @Test
  public void incompleteGreaterThan() {
    // 5 >
    IncompleteGreaterThan i = new IncompleteGreaterThan(new Terminal(new CellValue(5)));
    assertEquals("5 >", i.toString());
    Expression completed = i.complete(new Terminal(new CellValue(4)));
    assertTrue(completed.evaluate().isTruthy());
    completed = i.complete(new Terminal(new CellValue(6)));
    assertFalse(completed.evaluate().isTruthy());
  }

  @Test
  public void incompleteLessThanOrEqualTo() {
    // 5 <=
    IncompleteLessThanOrEqualTo i = new IncompleteLessThanOrEqualTo(new Terminal(new CellValue(5)));
    assertEquals("5 <=", i.toString());
    Expression completed = i.complete(new Terminal(new CellValue(5)));
    assertTrue(completed.evaluate().isTruthy());
    completed = i.complete(new Terminal(new CellValue(4)));
    assertFalse(completed.evaluate().isTruthy());
    completed = i.complete(new Terminal(new CellValue(6)));
    assertTrue(completed.evaluate().isTruthy());
  }

  @Test
  public void incompleteGreaterThanOrEqualTo() {
    // 5 >=
    IncompleteGreaterThanOrEqualTo i = new IncompleteGreaterThanOrEqualTo(new Terminal(new CellValue(5)));
    assertEquals("5 >=", i.toString());
    Expression completed = i.complete(new Terminal(new CellValue(5)));
    assertTrue(completed.evaluate().isTruthy());
    completed = i.complete(new Terminal(new CellValue(6)));
    assertFalse(completed.evaluate().isTruthy());
    completed = i.complete(new Terminal(new CellValue(4)));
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

  @Test
  public void incompleteEqualToError() {
    // 5 ==
    IncompleteEqualTo i = new IncompleteEqualTo(new Terminal(new CellValue(5)));
    assertThrows(RuntimeException.class, () -> i.complete());
    assertThrows(RuntimeException.class, () -> i.complete(
        new Terminal(new CellValue(5)),
        new Terminal(new CellValue(6))));
  }

  @Test
  public void incompleteNotEqualToError() {
    // 5 !=
    IncompleteNotEqualTo i = new IncompleteNotEqualTo(new Terminal(new CellValue(5)));
    assertThrows(RuntimeException.class, () -> i.complete());
    assertThrows(RuntimeException.class, () -> i.complete(
        new Terminal(new CellValue(5)),
        new Terminal(new CellValue(6))));
  }

  @Test
  public void incompleteLessThanError() {
    // 5 <
    IncompleteLessThan i = new IncompleteLessThan(new Terminal(new CellValue(5)));
    assertThrows(RuntimeException.class, () -> i.complete());
    assertThrows(RuntimeException.class, () -> i.complete(
        new Terminal(new CellValue(4)),
        new Terminal(new CellValue(6))));
  }

  @Test
  public void incompleteGreaterThanError() {
    // 5 >
    IncompleteGreaterThan i = new IncompleteGreaterThan(new Terminal(new CellValue(5)));
    assertThrows(RuntimeException.class, () -> i.complete());
    assertThrows(RuntimeException.class, () -> i.complete(
        new Terminal(new CellValue(4)),
        new Terminal(new CellValue(6))));
  }

  @Test
  public void incompleteLessThanOrEqualToError() {
    // 5 <=
    IncompleteLessThanOrEqualTo i = new IncompleteLessThanOrEqualTo(new Terminal(new CellValue(5)));
    assertThrows(RuntimeException.class, () -> i.complete());
    assertThrows(RuntimeException.class, () -> i.complete(
        new Terminal(new CellValue(4)),
        new Terminal(new CellValue(6))));
  }

  @Test
  public void incompleteGreaterThanOrEqualToError() {
    // 5 >=
    IncompleteGreaterThanOrEqualTo i = new IncompleteGreaterThanOrEqualTo(new Terminal(new CellValue(5)));
    assertThrows(RuntimeException.class, () -> i.complete());
    assertThrows(RuntimeException.class, () -> i.complete(
        new Terminal(new CellValue(4)),
        new Terminal(new CellValue(6))));
  }

}
