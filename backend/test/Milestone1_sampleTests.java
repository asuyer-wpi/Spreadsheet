import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import spreadsheet.Model.CellRepository;
import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.Addition;
import spreadsheet.Model.Expression.Division;
import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Expression.Multiplication;
import spreadsheet.Model.Expression.Subtraction;
import spreadsheet.Model.Expression.Terminal;
import spreadsheet.Model.Parser.ExpressionParser;

import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedList;
import java.util.Queue;

public class Milestone1_sampleTests {
  private CellRepository repository;
  private static Method postfixToExpression;

  @BeforeEach
  void setup() {
    
  }

  @BeforeAll
  static void init() throws NoSuchMethodException, SecurityException {
    Class<?> clazz = ExpressionParser.class; 
    postfixToExpression = clazz.getDeclaredMethod("postfixToExpression", Queue.class);
    postfixToExpression.setAccessible(true);
  }

  // Milestone 1 sample tests

  @Test
  public void terminalNodeTest() {
    Terminal t = new Terminal(new CellValue(2.5));
    CellValue result = t.evaluate();
    assertTrue(result.isDouble());

    Double val = result.asDouble();
    assertNotNull(val);
    assertEquals(2.5, val.doubleValue());
  }

  @Test
  public void additionNodeTest() {
    Terminal t1 = new Terminal(new CellValue(2.5));
    Terminal t2 = new Terminal(new CellValue(5.5));
    Addition a = new Addition(t1, t2);
    Double result = a.evaluate().asDouble();
    assertNotNull(result);
    assertEquals(8, result.doubleValue());
  }

  @Test
  public void subtractionNodeTest() {
    Terminal t1 = new Terminal(new CellValue(2.5));
    Terminal t2 = new Terminal(new CellValue(5.5));
    Subtraction a = new Subtraction(t1, t2);
    Double result = a.evaluate().asDouble();
    assertNotNull(result);
    assertEquals(-3, result.doubleValue());
  }

  @Test
  public void multiplicationNodeTest() {
    Terminal t1 = new Terminal(new CellValue(2));
    Terminal t2 = new Terminal(new CellValue(5));
    Multiplication a = new Multiplication(t1, t2);
    Double result = a.evaluate().asDouble();
    assertNotNull(result);
    assertEquals(10, result.doubleValue());
  }

  @Test
  public void divisionNodeTest() {
    Terminal t1 = new Terminal(new CellValue(6));
    Terminal t2 = new Terminal(new CellValue(2));
    Division a = new Division(t1, t2);
    Double result = a.evaluate().asDouble();
    assertNotNull(result);
    assertEquals(3, result.doubleValue());
  }

  @Test
  public void nestedOperationTest() {
    // Expression: (1 + 2) * 3
    Terminal t1 = new Terminal(new CellValue(1));
    Terminal t2 = new Terminal(new CellValue(2));
    Terminal t3 = new Terminal(new CellValue(3));
    Addition a = new Addition(t1, t2);
    Multiplication m = new Multiplication(a, t3);
    Double result = m.evaluate().asDouble();
    assertNotNull(result);
    assertEquals(9, result.doubleValue());
  }

  @Test
  public void postfixToExpression_constant() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
    Queue<String> outputQueue = new LinkedList<>();
    outputQueue.add("11.0");
    Expression result = (Expression) postfixToExpression.invoke(null, outputQueue);

    CellValue evaluated = result.evaluate();
    assertFalse(evaluated.isEmpty());
    assertTrue(evaluated.isDouble());
    assertEquals(11.0, evaluated.asDouble());
  }

  @Test
  public void postfixToExpression_sum() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
    Queue<String> outputQueue = new LinkedList<>();
    outputQueue.add("10.0");
    outputQueue.add("5.0");
    outputQueue.add("+");
    Expression result = (Expression) postfixToExpression.invoke(null, outputQueue);
    CellValue evaluated = result.evaluate();

    assertFalse(evaluated.isEmpty());
    assertTrue(evaluated.isDouble());
    assertEquals(15.0, evaluated.asDouble());
  }

  // The following 7 tests were given

  @Test
  public void testEvaluate_constant() {
    String raw = "11.0";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(11.0, value.asDouble());
  }

  @Test
  public void testEvaluate_constantAsExpr() {
    String raw = "=11.0";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(11.0, value.asDouble());
  }

  @Test
  public void testEvaluate_SimpleArithmetic1() {
    String raw = "=5+3*2";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(11.0, value.asDouble());
  }

  @Test
  public void testEvaluate_SimpleArithmetic2() {
    String raw = "=(1+9)+4*2";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(18.0, value.asDouble());
  }

  @Test
  public void testEvaluate_SimpleArithmetic3() {
    String raw = "=(1+2+3+4+5)*2-30/2.5*5";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(-30.0, value.asDouble());
  }

  @Test
  public void testEvaluate_SimpleArithmetic4() {
    String raw = "=2+10*3+10/4.0";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(34.5, value.asDouble());
  }

  @Test
  public void testEvaluate_SimpleArithmetic5() {
    String raw = "=5+4*(2+100/(10.5-2.5))";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(63.0, value.asDouble());
  }

  // The following tests were written by me

  @Test
  public void testEvaluate_SimpleArithmetic6() {
    String raw = "=4 * (5/2 + (3 - 1) * (-4 + 1/2))";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(-18.0, value.asDouble());
  }

  @Test
  public void testEvaluate_SimpleArithmetic7() {
    String raw = "=4 * (5/2 + (3 - 1) * (-4 + 1/2))";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(-18.0, value.asDouble());
  }

  @Test
  public void testEvaluate_SimpleArithmetic8() {
    String raw = "-5 * 2 + (1 - 6 / (3 - 8 / (3 + 5)))";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(-12, value.asDouble());
  }

}
