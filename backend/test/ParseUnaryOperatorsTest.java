/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;

import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Expression.Increment;
import spreadsheet.Model.Expression.Multiplication;
import spreadsheet.Model.Expression.Decrement;
import spreadsheet.Model.Expression.Neg;
import spreadsheet.Model.Expression.Sum;
import spreadsheet.Model.Expression.Abs;
import spreadsheet.Model.Expression.CellReference;
import spreadsheet.Model.Expression.Terminal;
import spreadsheet.Model.Parser.DefaultExpressionFactory;
import spreadsheet.Model.Parser.DefaultTokenGenerator;
import spreadsheet.Model.Parser.ExpressionParser2;
import spreadsheet.Model.Parser.MaximalMunchLexer;
import spreadsheet.Model.Parser.RecursiveDescentParser;

@TestInstance(Lifecycle.PER_CLASS)
public class ParseUnaryOperatorsTest {

  private ExpressionParser2 parser;

  @BeforeAll
  public void init() {
    parser = new ExpressionParser2(
        new MaximalMunchLexer(new DefaultTokenGenerator()),
        new RecursiveDescentParser(new DefaultExpressionFactory()));
  }

  private Expression parse(String raw) {
    return assertDoesNotThrow(() -> parser.convertExpression(raw));
  }

  @Test
  public void incrementFive() {
    Expression result = parse("++5");
    assertNotNull(result);
    assertInstanceOf(Increment.class, result);
    assertEquals(1, result.getOperands().size());
    assertInstanceOf(Terminal.class, result.getOperands().get(0));
  }

  @Test
  public void incrementProduct() {
    Expression result = parse("++(10 * 3)");
    assertNotNull(result);
    assertInstanceOf(Increment.class, result);
    assertEquals(1, result.getOperands().size());
    Expression op = result.getOperands().get(0);
    assertInstanceOf(Multiplication.class, op);
    assertInstanceOf(Terminal.class, op.getOperands().get(0));
    assertInstanceOf(Terminal.class, op.getOperands().get(1));
  }

  @Test
  public void decrementSummation() {
    Expression result = parse("--SUM(1, 2, 3)");
    assertNotNull(result);
    assertInstanceOf(Decrement.class, result);
    assertEquals(1, result.getOperands().size());
    Expression op = result.getOperands().get(0);
    assertInstanceOf(Sum.class, op);
    assertInstanceOf(Terminal.class, op.getOperands().get(0));
    assertInstanceOf(Terminal.class, op.getOperands().get(1));
    assertInstanceOf(Terminal.class, op.getOperands().get(2));
  }

  @Test
  public void decrementAbsNegativeNumber() {
    Expression result = parse("--ABS(-10)");
    assertNotNull(result);
    assertInstanceOf(Decrement.class, result);
    assertEquals(1, result.getOperands().size());
    Expression op = result.getOperands().get(0);
    assertInstanceOf(Abs.class, op);
    assertInstanceOf(Terminal.class, op.getOperands().get(0));
  }

  @Test
  public void negCellReference() {
    Expression result = parse("NEG(B2)");
    assertNotNull(result);
    assertInstanceOf(Neg.class, result);
    assertEquals(1, result.getOperands().size());
    Expression op = result.getOperands().get(0);
    assertInstanceOf(CellReference.class, op);
  }

}
