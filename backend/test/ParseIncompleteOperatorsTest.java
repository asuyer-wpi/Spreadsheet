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
import spreadsheet.Model.Expression.Terminal;
import spreadsheet.Model.Parser.DefaultExpressionFactory;
import spreadsheet.Model.Parser.DefaultTokenGenerator;
import spreadsheet.Model.Parser.ExpressionParser2;
import spreadsheet.Model.Parser.MaximalMunchLexer;
import spreadsheet.Model.Parser.RecursiveDescentParser;

@TestInstance(Lifecycle.PER_CLASS)
public class ParseIncompleteOperatorsTest {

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
  public void not() {
    Expression result = parse("!");
    assertNotNull(result);
    assertInstanceOf(IncompleteNot.class, result);
  }

  @Test
  public void twoEquals() {
    Expression result = parse("2 == ");
    assertNotNull(result);
    assertInstanceOf(IncompleteEqualTo.class, result);
    assertEquals(1, result.getOperands().size());
    assertInstanceOf(Terminal.class, result.getOperands().get(0));
  }

  @Test
  public void twoNotEqualToT() {
    Expression result = parse("2 !=");
    assertNotNull(result);
    assertInstanceOf(IncompleteNotEqualTo.class, result);
    assertEquals(1, result.getOperands().size());
    assertInstanceOf(Terminal.class, result.getOperands().get(0));
  }

  @Test
  public void twoLessThan() {
    Expression result = parse("2 < ");
    assertNotNull(result);
    assertInstanceOf(IncompleteLessThan.class, result);
    assertEquals(1, result.getOperands().size());
    assertInstanceOf(Terminal.class, result.getOperands().get(0));
  }

  @Test
  public void A1GreaterThanOrEqual() {
    Expression result = parse("A1 >=");
    assertNotNull(result);
    assertInstanceOf(IncompleteGreaterThanOrEqualTo.class, result);
    assertEquals(1, result.getOperands().size());
    assertInstanceOf(CellReference.class, result.getOperands().get(0));
  }

  @Test
  public void tenLessThanOrEqual() {
    Expression result = parse("10 <=");
    assertNotNull(result);
    assertInstanceOf(IncompleteLessThanOrEqualTo.class, result);
    assertEquals(1, result.getOperands().size());
    assertInstanceOf(Terminal.class, result.getOperands().get(0));
  }

  @Test
  public void trueOr() {
    Expression result = parse("TRUE ||");
    assertNotNull(result);
    assertInstanceOf(IncompleteOr.class, result);
    assertEquals(1, result.getOperands().size());
    assertInstanceOf(Terminal.class, result.getOperands().get(0));
  }

  @Test
  public void oneLessThanTwoAnd() {
    Expression result = parse("1 < 2 && ");
    assertNotNull(result);
    assertInstanceOf(IncompleteAnd.class, result);
    assertEquals(1, result.getOperands().size());
    assertInstanceOf(LessThan.class, result.getOperands().get(0));
  }

  @Test
  public void ifThreeLessThanThenA1ElseB2() {
    // Incomplete expression as argument to function
    Expression result = parse("IF(3 <, A1, B2)");
    assertNotNull(result);
    assertInstanceOf(If.class, result);
    assertEquals(3, result.getOperands().size());
    assertInstanceOf(IncompleteLessThan.class, result.getOperands().get(0));
    assertInstanceOf(CellReference.class, result.getOperands().get(1));
    assertInstanceOf(CellReference.class, result.getOperands().get(2));
  }

}
