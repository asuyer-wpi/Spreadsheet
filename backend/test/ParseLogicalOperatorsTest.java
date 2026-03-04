/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;

import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Parser.DefaultExpressionFactory;
import spreadsheet.Model.Parser.DefaultTokenGenerator;
import spreadsheet.Model.Parser.ExpressionParser2;
import spreadsheet.Model.Parser.MaximalMunchLexer;
import spreadsheet.Model.Parser.RecursiveDescentParser;

@TestInstance(Lifecycle.PER_CLASS)
public class ParseLogicalOperatorsTest {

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
  public void notTrue() {
    Expression result = parse("!TRUE");
    assertNotNull(result);
    CellValue evaluated = result.evaluate();
    assertTrue(evaluated.isBoolean());
    assertFalse(evaluated.isTruthy());
  }
  
}
