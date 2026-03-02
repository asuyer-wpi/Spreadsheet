/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.CellReference;
import spreadsheet.Model.Expression.If;
import spreadsheet.Model.Expression.Terminal;

public class IfTest {

  @Test
  public void terminalAsTrue() {
    Terminal condition = new Terminal(new CellValue(true));
    If i = new If(condition,
        new Terminal(new CellValue(100)),
        new Terminal(new CellValue(200)));
    assertEquals(100, i.evaluate().asDouble());
  }

  @Test
  public void terminalAsFalse() {
    Terminal condition = new Terminal(new CellValue(false));
    If i = new If(condition,
        new Terminal(new CellValue(100)),
        new Terminal(new CellValue(200)));
    assertEquals(200, i.evaluate().asDouble());
  }

  @Test
  public void numericTruthyTerminal() {
    // All nonzero numbers are truthy
    Terminal condition = new Terminal(new CellValue(5.1));
    If i = new If(condition,
        new Terminal(new CellValue(100)),
        new Terminal(new CellValue(200)));
    assertEquals(100, i.evaluate().asDouble());
  }

  @Test
  public void numericFalsyTerminal() {
    Terminal condition = new Terminal(new CellValue(0));
    If i = new If(condition,
        new Terminal(new CellValue(100)),
        new Terminal(new CellValue(200)));
    assertEquals(200, i.evaluate().asDouble());
  }

  @Test
  public void nullTerminalFalsey() {
    Terminal condition = new Terminal(new CellValue(null));
    If i = new If(condition,
        new Terminal(new CellValue(100)),
        new Terminal(new CellValue(200)));
    assertEquals(200, i.evaluate().asDouble());
  }

  @Test
  public void cellReferenceRangeFalsey() {
    CellReference condition = new CellReference("A1:B5");
    If i = new If(condition,
        new Terminal(new CellValue(100)),
        new Terminal(new CellValue(200)));
    assertEquals(200, i.evaluate().asDouble());
  }

  @Test
  public void toStringWithTerminal1() {
    Terminal condition = new Terminal(new CellValue(false));
    If i = new If(condition,
        new Terminal(new CellValue(100)),
        new Terminal(new CellValue(200)));
    assertEquals("IF(false, 100, 200)", i.toString());
  }

  @Test
  public void toStringWithTerminal2() {
    Terminal condition = new Terminal(new CellValue(5.1));
    If i = new If(condition,
        new Terminal(new CellValue(100)),
        new Terminal(new CellValue(200)));
    assertEquals("IF(5.1, 100, 200)", i.toString());
  }

}
