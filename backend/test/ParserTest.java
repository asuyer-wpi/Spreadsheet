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

public class ParserTest {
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

}
