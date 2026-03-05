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
import spreadsheet.Model.Expression.And;
import spreadsheet.Model.Expression.CellReference;
import spreadsheet.Model.Expression.EqualTo;
import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Expression.GreaterThanOrEqualTo;
import spreadsheet.Model.Expression.LessThan;
import spreadsheet.Model.Expression.LessThanOrEqualTo;
import spreadsheet.Model.Expression.If;
import spreadsheet.Model.Expression.Not;
import spreadsheet.Model.Expression.NotEqualTo;
import spreadsheet.Model.Expression.Or;
import spreadsheet.Model.Expression.Terminal;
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
  public void notTrue() {
    Expression result = parse("!TRUE");
    assertNotNull(result);
    assertInstanceOf(Not.class, result);
    assertEquals(1, result.getOperands().size());
    assertInstanceOf(Terminal.class, result.getOperands().get(0));
    CellValue evaluated = result.evaluate();
    assertTrue(evaluated.isBoolean());
    assertFalse(evaluated.isTruthy());
  }

  @Test
  public void ifTrueTwoThree() {
    Expression result = parse("IF(TRUE, 2, 3)");
    assertNotNull(result);
    assertInstanceOf(If.class, result);
    assertEquals(3, result.getOperands().size());
    assertInstanceOf(Terminal.class, result.getOperands().get(0));
    assertInstanceOf(Terminal.class, result.getOperands().get(1));
    assertInstanceOf(Terminal.class, result.getOperands().get(2));
    CellValue evaluated = result.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(2, evaluated.asDouble());
  }

  @Test
  public void twoEqualsThree() {
    Expression result = parse("2 == 3");
    assertNotNull(result);
    assertInstanceOf(EqualTo.class, result);
    assertEquals(2, result.getOperands().size());
    assertInstanceOf(Terminal.class, result.getOperands().get(0));
    assertInstanceOf(Terminal.class, result.getOperands().get(1));
    CellValue evaluated = result.evaluate();
    assertTrue(evaluated.isBoolean());
    assertFalse(evaluated.isTruthy());
  }

  @Test
  public void twoNotEqualToThree() {
    Expression result = parse("2 != 3");
    assertNotNull(result);
    assertInstanceOf(NotEqualTo.class, result);
    assertEquals(2, result.getOperands().size());
    assertInstanceOf(Terminal.class, result.getOperands().get(0));
    assertInstanceOf(Terminal.class, result.getOperands().get(1));
    CellValue evaluated = result.evaluate();
    assertTrue(evaluated.isBoolean());
    assertTrue(evaluated.isTruthy());
  }

  @Test
  public void twoLessThanThree() {
    Expression result = parse("2 < 3");
    assertNotNull(result);
    assertInstanceOf(LessThan.class, result);
    assertEquals(2, result.getOperands().size());
    assertInstanceOf(Terminal.class, result.getOperands().get(0));
    assertInstanceOf(Terminal.class, result.getOperands().get(1));
    CellValue evaluated = result.evaluate();
    assertTrue(evaluated.isBoolean());
    assertTrue(evaluated.isTruthy());
  }

  @Test
  public void fiveGreaterThanOrEqualToA1() {
    Expression result = parse("5 >= A1");
    assertNotNull(result);
    assertInstanceOf(GreaterThanOrEqualTo.class, result);
    assertEquals(2, result.getOperands().size());
    assertInstanceOf(Terminal.class, result.getOperands().get(0));
    assertInstanceOf(CellReference.class, result.getOperands().get(1));
    CellValue evaluated = result.evaluate();
    assertTrue(evaluated.isBoolean());
    assertFalse(evaluated.isTruthy());
  }

  @Test
  public void tenLessThanOrEqualToA1() {
    Expression result = parse("5 <= A1");
    assertNotNull(result);
    assertInstanceOf(LessThanOrEqualTo.class, result);
    assertEquals(2, result.getOperands().size());
    assertInstanceOf(Terminal.class, result.getOperands().get(0));
    assertInstanceOf(CellReference.class, result.getOperands().get(1));
    CellValue evaluated = result.evaluate();
    assertTrue(evaluated.isBoolean());
    assertTrue(evaluated.isTruthy());
  }

  @Test
  public void trueOrFalse() {
    Expression result = parse("TRUE || FALSE");
    assertNotNull(result);
    assertInstanceOf(Or.class, result);
    assertEquals(2, result.getOperands().size());
    assertInstanceOf(Terminal.class, result.getOperands().get(0));
    assertInstanceOf(Terminal.class, result.getOperands().get(1));
    CellValue evaluated = result.evaluate();
    assertTrue(evaluated.isBoolean());
    assertTrue(evaluated.isTruthy());
  }

  @Test
  public void oneLessThanTwoAndTrue() {
    // 1 < 2 && TRUE = (1 < 2) && TRUE
    Expression result = parse("1 < 2 && TRUE");
    assertNotNull(result);
    assertInstanceOf(And.class, result);
    assertEquals(2, result.getOperands().size());
    assertInstanceOf(LessThan.class, result.getOperands().get(0));
    assertInstanceOf(Terminal.class, result.getOperands().get(1));
    CellValue evaluated = result.evaluate();
    assertTrue(evaluated.isBoolean());
    assertTrue(evaluated.isTruthy());
  }

  @Test
  public void ifThreeLessThanTwoThanA1ElseB2() {
    Expression result = parse("IF(3 < 2, A1, B2)");
    assertNotNull(result);
    assertInstanceOf(If.class, result);
    assertEquals(3, result.getOperands().size());
    assertInstanceOf(LessThan.class, result.getOperands().get(0));
    assertInstanceOf(CellReference.class, result.getOperands().get(1));
    assertInstanceOf(CellReference.class, result.getOperands().get(2));
    CellValue evaluated = result.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(20, evaluated.asDouble());
  }

  @Test
  public void ifA1EqualsTwoThenFiveElseTen() {
    Expression result = parse("IF(A1 == 2, 5, 10)");
    assertNotNull(result);
    assertInstanceOf(If.class, result);
    assertEquals(3, result.getOperands().size());
    assertInstanceOf(EqualTo.class, result.getOperands().get(0));
    assertInstanceOf(Terminal.class, result.getOperands().get(1));
    assertInstanceOf(Terminal.class, result.getOperands().get(2));
    CellValue evaluated = result.evaluate();
    assertTrue(evaluated.isDouble());
    assertEquals(10, evaluated.asDouble());
  }

}
