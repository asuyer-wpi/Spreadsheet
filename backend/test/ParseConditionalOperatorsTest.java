/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;

import spreadsheet.Model.CellRepository;
import spreadsheet.Model.Cell.Cell;
import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.IncompleteAnd;
import spreadsheet.Model.Expression.CellReference;
import spreadsheet.Model.Expression.CountIf;
import spreadsheet.Model.Expression.IncompleteEqualTo;
import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Expression.IncompleteGreaterThanOrEqualTo;
import spreadsheet.Model.Expression.IncompleteLessThan;
import spreadsheet.Model.Expression.IncompleteLessThanOrEqualTo;
import spreadsheet.Model.Expression.If;
import spreadsheet.Model.Expression.IncompleteNot;
import spreadsheet.Model.Expression.IncompleteNotEqualTo;
import spreadsheet.Model.Expression.IncompleteOr;
import spreadsheet.Model.Expression.LessThan;
import spreadsheet.Model.Expression.SumIf;
import spreadsheet.Model.Expression.Terminal;
import spreadsheet.Model.Parser.DefaultExpressionFactory;
import spreadsheet.Model.Parser.DefaultTokenGenerator;
import spreadsheet.Model.Parser.ExpressionParser2;
import spreadsheet.Model.Parser.MaximalMunchLexer;
import spreadsheet.Model.Parser.RecursiveDescentParser;

@TestInstance(Lifecycle.PER_CLASS)
public class ParseConditionalOperatorsTest {

  private ExpressionParser2 parser;

  @BeforeAll
  public void init() {
    parser = new ExpressionParser2(
        new MaximalMunchLexer(new DefaultTokenGenerator()),
        new RecursiveDescentParser(new DefaultExpressionFactory()));
  }

  @BeforeEach
  public void setup() {
    CellRepository repository = CellRepository.getInstance();
    repository.addCellComponent(0, 0, new Cell(new CellValue(Double.valueOf(10)))); // A1=10
    repository.addCellComponent(1, 1, new Cell(new CellValue(Double.valueOf(20)))); // B2=20
  }

  private Expression parse(String raw) {
    return assertDoesNotThrow(() -> parser.convertExpression(raw));
  }

  @Test
  public void sumIfLessThanFive() {
    Expression result = parse("SUMIF(5 >=, 1, 2, A1, 9)");
    assertNotNull(result);
    assertInstanceOf(SumIf.class, result);
    assertEquals(5, result.getOperands().size());
  }

  @Test
  public void sumIfEqualToZero() {
    Expression result = parse("SUMIF(0 ==, 0, 3 - 3, 2 * 4)");
    assertNotNull(result);
    assertInstanceOf(SumIf.class, result);
    assertEquals(4, result.getOperands().size());
  }

  @Test
  public void sumIfLessThanZero() {
    Expression result = parse("SUMIF(0 >=, B1:B3)");
    assertNotNull(result);
    assertInstanceOf(SumIf.class, result);
    assertEquals(2, result.getOperands().size());
  }

  @Test
  public void countIfLessThanFive() {
    Expression result = parse("COUNTIF(5 >=, 1, 2, A1, 9)");
    assertNotNull(result);
    assertInstanceOf(CountIf.class, result);
    assertEquals(5, result.getOperands().size());
  }

  @Test
  public void countIfEqualToZero() {
    Expression result = parse("COUNTIF(0 ==, 0, 3 - 3, 2 * 4)");
    assertNotNull(result);
    assertInstanceOf(CountIf.class, result);
    assertEquals(4, result.getOperands().size());
  }

}
