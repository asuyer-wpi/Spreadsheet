/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Parser.ExpressionParser;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Testing of `Expressionparser.postfixToExpression`
 */
public class PostfixToExpressionTest {
  private static Method postfixToExpression;

  @BeforeAll
  static void init() throws NoSuchMethodException, SecurityException {
    // Construct the `postfixToExpression` method of the `ExpressionParser` class
    // so that it can be tested in isolation
    Class<?> clazz = ExpressionParser.class;
    postfixToExpression = clazz.getDeclaredMethod("postfixToExpression", Queue.class);
    postfixToExpression.setAccessible(true);
  }

  @Test
  public void singleConstant() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
    Queue<String> outputQueue = new LinkedList<>();
    outputQueue.add("11.0");
    Expression result = (Expression) postfixToExpression.invoke(null, outputQueue);

    CellValue evaluated = result.evaluate();
    assertFalse(evaluated.isEmpty());
    assertTrue(evaluated.isDouble());
    assertEquals(11.0, evaluated.asDouble());
  }

  @Test
  public void sumOfTwoConstants() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
    // 10.0 5.0 +  -->  10.0 + 5.0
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

  @Test
  public void sumOfThreeConstants() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
    // 1 2 3 + +  -->  1 + (2 + 3)
    Queue<String> outputQueue = new LinkedList<>();
    outputQueue.add("1");
    outputQueue.add("2");
    outputQueue.add("3");
    outputQueue.add("+");
    outputQueue.add("+");
    Expression result = (Expression) postfixToExpression.invoke(null, outputQueue);
    CellValue evaluated = result.evaluate();

    assertFalse(evaluated.isEmpty());
    assertTrue(evaluated.isDouble());
    assertEquals(6, evaluated.asDouble());
  }

  @Test
  public void sumAndMultiplication() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
    // 4 2 3 + *  -->  4 * (2 + 3)
    Queue<String> outputQueue = new LinkedList<>();
    outputQueue.add("4");
    outputQueue.add("2");
    outputQueue.add("3");
    outputQueue.add("+");
    outputQueue.add("*");
    Expression result = (Expression) postfixToExpression.invoke(null, outputQueue);
    CellValue evaluated = result.evaluate();

    assertFalse(evaluated.isEmpty());
    assertTrue(evaluated.isDouble());
    assertEquals(20, evaluated.asDouble());
  }

  @Test
  public void nestedOperations() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
    // 4 6 3 / 1 + *  -->  4 * ((6 / 3) + 1)
    Queue<String> outputQueue = new LinkedList<>();
    outputQueue.add("4");
    outputQueue.add("6");
    outputQueue.add("3");
    outputQueue.add("/");
    outputQueue.add("1");
    outputQueue.add("+");
    outputQueue.add("*");
    Expression result = (Expression) postfixToExpression.invoke(null, outputQueue);
    CellValue evaluated = result.evaluate();

    assertFalse(evaluated.isEmpty());
    assertTrue(evaluated.isDouble());
    assertEquals(12, evaluated.asDouble());
  }

}
