/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import spreadsheet.Model.Expression.*;
import spreadsheet.Model.Cell.CellValue;

public class ExpressionToStringTest {

  @Test
  public void terminalDouble() {
    Expression node = new Terminal(new CellValue(5.2));
    assertEquals("5.2", node.toString());
  }

  @Test
  public void terminalInteger() {
    Expression node = new Terminal(new CellValue(12));
    assertEquals("12", node.toString());
  }

  @Test
  public void terminalString() {
    Expression node = new Terminal(new CellValue("abc"));
    assertEquals("abc", node.toString());
  }

  @Test
  public void additionWithDoubles() {
    Expression node = new Addition(
      new Terminal(new CellValue(1.3)),
      new Terminal(new CellValue(2.7))
    );
    assertEquals("1.3 + 2.7", node.toString());
  }

  @Test
  public void subtractionWithDoubles() {
    Expression node = new Subtraction(
      new Terminal(new CellValue(1.3)),
      new Terminal(new CellValue(2.7))
    );
    assertEquals("1.3 - 2.7", node.toString());
  }

  @Test
  public void multiplicationWithDoubles() {
    Expression node = new Multiplication(
      new Terminal(new CellValue(1.3)),
      new Terminal(new CellValue(2.7))
    );
    assertEquals("1.3 * 2.7", node.toString());
  }

  @Test
  public void divisionWithDoubles() {
    Expression node = new Division(
      new Terminal(new CellValue(1.3)),
      new Terminal(new CellValue(2.7))
    );
    assertEquals("1.3 / 2.7", node.toString());
  }

  @Test
  public void leftNestedOperation() {
    Expression node = new Addition(
      new Division(
        new Terminal(new CellValue(1.3)),
        new Terminal(new CellValue(2.7))
      ),
      new Terminal(new CellValue(5))
    );
    assertEquals("(1.3 / 2.7) + 5", node.toString());
  }

  @Test
  public void rightNestedOperation() {
    Expression node = new Addition(
      new Terminal(new CellValue(5)),
      new Division(
        new Terminal(new CellValue(1.3)),
        new Terminal(new CellValue(2.7))
      )
    );
    assertEquals("5 + (1.3 / 2.7)", node.toString());
  }

  @Test
  public void leftAndRightNestedOperation() {
    Expression node = new Addition(
      new Division(
        new Terminal(new CellValue(1.3)),
        new Terminal(new CellValue(2.7))
      ),
      new Multiplication(
        new Terminal(new CellValue(5)),
        new Terminal(new CellValue(6))
      )
    );
    assertEquals("(1.3 / 2.7) + (5 * 6)", node.toString());
  }

  @Test
  public void sumWithDoubles() {
    Expression node = new Sum(
      new Terminal(new CellValue(1.3)),
      new Terminal(new CellValue(2.7))
    );
    assertEquals("SUM(1.3, 2.7)", node.toString());
  }

  @Test
  public void countWithDoubles() {
    Expression node = new Count(
      new Terminal(new CellValue(1.3)),
      new Terminal(new CellValue(2.7)),
      new Terminal(new CellValue(3.1))
    );
    assertEquals("COUNT(1.3, 2.7, 3.1)", node.toString());
  }

  @Test
  public void countAWithDoubles() {
    Expression node = new CountA(
      new Terminal(new CellValue(1.3)),
      new Terminal(new CellValue(2.7)),
      new Terminal(new CellValue(3.1))
    );
    assertEquals("COUNTA(1.3, 2.7, 3.1)", node.toString());
  }

  @Test
  public void aveWithDoubles() {
    Expression node = new Ave(
      new Terminal(new CellValue(1.3)),
      new Terminal(new CellValue(2.7))
    );
    assertEquals("AVE(1.3, 2.7)", node.toString());
  }

  @Test
  public void aggregateInsideArithmetic() {
    Expression node = new Division(
      new Terminal(new CellValue(1.3)),
      new Sum(
        new Terminal(new CellValue(2.7)),
        new Terminal(new CellValue(3.1))
      )
    );
    assertEquals("1.3 / SUM(2.7, 3.1)", node.toString());
  }
  
}
