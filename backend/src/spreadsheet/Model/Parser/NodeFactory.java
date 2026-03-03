/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.function.Function;

import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Expression.Terminal;

public class NodeFactory {

  private Map<String, Function<List<Expression>, Expression>> nodeFactories;

  public NodeFactory() {
    nodeFactories = new HashMap<>();
  }

  /**
   * Add a new {@code symbol} for this factory to support. The {@code factory}
   * function constructs the node that corresponds to the {@code symbol} with a
   * list of {@code Expression} operands as its only argument.
   */
  public void addSymbol(String symbol, Function<List<Expression>, Expression> factory) {
    nodeFactories.put(symbol, factory);
  }

  /**
   * Remove factory support for the provided {@code symbol}.
   */
  public void removeSymbol(String symbol) {
    nodeFactories.remove(symbol);
  }

  /**
   * Construct an {@code AggregateOperation} node corresponding to {@code symbol}
   * with the given {@code Operands}.
   */
  public Expression createAggregate(String symbol, List<Expression> operands) {
    Function<List<Expression>, Expression> factory = nodeFactories.get(symbol);
    if (factory == null) {
      return null;
    }
    return factory.apply(operands);
  }

  /**
   * Construct an {@code ArithmeticOperation} node corresponding to {@code symbol}
   * with the given {@code left} and {@code right} operands.
   */
  public Expression createArithmetic(String symbol, Expression left, Expression right) {
    Function<List<Expression>, Expression> factory = nodeFactories.get(symbol);
    if (factory == null) {
      return null;
    }
    return factory.apply(List.of(left, right));
  }

  /**
   * Construct a {@code Terminal} node with the given {@code strValue}. The value
   * will be converted into a number if possible, or left as a string otherwise.
   */
  public Terminal createTerminal(String strValue) {
    Object value;

    // Try parsing as an Integer, then a Double, then revert back to String
    try {
      value = Integer.valueOf(strValue);
    } catch (NumberFormatException eInt) {
      try {
        value = Double.valueOf(strValue);
      } catch (NumberFormatException eDouble) {
        value = strValue;
      }
    }

    return new Terminal(new CellValue(value));
  }

}
