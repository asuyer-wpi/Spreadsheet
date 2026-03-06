/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.Abs;
import spreadsheet.Model.Expression.Addition;
import spreadsheet.Model.Expression.And;
import spreadsheet.Model.Expression.IncompleteAnd;
import spreadsheet.Model.Expression.Ave;
import spreadsheet.Model.Expression.CellReference;
import spreadsheet.Model.Expression.Count;
import spreadsheet.Model.Expression.CountA;
import spreadsheet.Model.Expression.CountIf;
import spreadsheet.Model.Expression.Decrement;
import spreadsheet.Model.Expression.Division;
import spreadsheet.Model.Expression.EqualTo;
import spreadsheet.Model.Expression.IncompleteEqualTo;
import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Expression.GreaterThan;
import spreadsheet.Model.Expression.IncompleteGreaterThan;
import spreadsheet.Model.Expression.GreaterThanOrEqualTo;
import spreadsheet.Model.Expression.IncompleteGreaterThanOrEqualTo;
import spreadsheet.Model.Expression.If;
import spreadsheet.Model.Expression.LessThan;
import spreadsheet.Model.Expression.IncompleteLessThan;
import spreadsheet.Model.Expression.LessThanOrEqualTo;
import spreadsheet.Model.Expression.Max;
import spreadsheet.Model.Expression.Median;
import spreadsheet.Model.Expression.Min;
import spreadsheet.Model.Expression.IncompleteLessThanOrEqualTo;
import spreadsheet.Model.Expression.Multiplication;
import spreadsheet.Model.Expression.Neg;
import spreadsheet.Model.Expression.Not;
import spreadsheet.Model.Expression.IncompleteNot;
import spreadsheet.Model.Expression.NotEqualTo;
import spreadsheet.Model.Expression.IncompleteNotEqualTo;
import spreadsheet.Model.Expression.IncompleteOperation;
import spreadsheet.Model.Expression.Or;
import spreadsheet.Model.Expression.IncompleteOr;
import spreadsheet.Model.Expression.Increment;
import spreadsheet.Model.Expression.Subtraction;
import spreadsheet.Model.Expression.Sum;
import spreadsheet.Model.Expression.SumIf;
import spreadsheet.Model.Expression.Terminal;
import spreadsheet.Model.Parser.Tokens.BooleanToken;
import spreadsheet.Model.Parser.Tokens.CellReferenceToken;
import spreadsheet.Model.Parser.Tokens.IdentifierToken;
import spreadsheet.Model.Parser.Tokens.NumberToken;
import spreadsheet.Model.Parser.Tokens.OperatorToken;

public class DefaultExpressionFactory implements ExpressionFactory {

  private static Map<String, Function<Expression[], Expression>> operatorCreatorMap;
  static {
    operatorCreatorMap = new HashMap<>();
    operatorCreatorMap.put("+", (operands) -> new Addition(operands[0], operands[1]));
    operatorCreatorMap.put("-", (operands) -> new Subtraction(operands[0], operands[1]));
    operatorCreatorMap.put("*", (operands) -> new Multiplication(operands[0], operands[1]));
    operatorCreatorMap.put("/", (operands) -> new Division(operands[0], operands[1]));
    operatorCreatorMap.put("!", (operands) -> operands.length == 0 ? new IncompleteNot() : new Not(operands[0]));
    operatorCreatorMap.put("&&",
        (operands) -> operands.length == 1 ? new IncompleteAnd(operands[0]) : new And(operands[0], operands[1]));
    operatorCreatorMap.put("||",
        (operands) -> operands.length == 1 ? new IncompleteOr(operands[0]) : new Or(operands[0], operands[1]));
    operatorCreatorMap.put(">",
        (operands) -> operands.length == 1 ? new IncompleteGreaterThan(operands[0])
            : new GreaterThan(operands[0], operands[1]));
    operatorCreatorMap.put("<",
        (operands) -> operands.length == 1 ? new IncompleteLessThan(operands[0])
            : new LessThan(operands[0], operands[1]));
    operatorCreatorMap.put(">=",
        (operands) -> operands.length == 1 ? new IncompleteGreaterThanOrEqualTo(operands[0])
            : new GreaterThanOrEqualTo(operands[0], operands[1]));
    operatorCreatorMap.put("<=",
        (operands) -> operands.length == 1 ? new IncompleteLessThanOrEqualTo(operands[0])
            : new LessThanOrEqualTo(operands[0], operands[1]));
    operatorCreatorMap.put("==",
        (operands) -> operands.length == 1 ? new IncompleteEqualTo(operands[0])
            : new EqualTo(operands[0], operands[1]));
    operatorCreatorMap.put("!=",
        (operands) -> operands.length == 1 ? new IncompleteNotEqualTo(operands[0])
            : new NotEqualTo(operands[0], operands[1]));
    operatorCreatorMap.put("++", (operands) -> new Increment(operands[0]));
    operatorCreatorMap.put("--", (operands) -> new Decrement(operands[0]));
    operatorCreatorMap.put("NEG", (operands) -> {
      if (operands.length != 1)
        throw new IndexOutOfBoundsException();
      return new Neg(operands[0]);
    });
    operatorCreatorMap.put("ABS", (operands) -> {
      if (operands.length != 1)
        throw new IndexOutOfBoundsException();
      return new Abs(operands[0]);
    });
    operatorCreatorMap.put("SUM", (operands) -> new Sum(operands));
    operatorCreatorMap.put("COUNT", (operands) -> new Count(operands));
    operatorCreatorMap.put("COUNTA", (operands) -> new CountA(operands));
    operatorCreatorMap.put("AVE", (operands) -> new Ave(operands));
    operatorCreatorMap.put("MAX", (operands) -> new Max(operands));
    operatorCreatorMap.put("MIN", (operands) -> new Min(operands));
    operatorCreatorMap.put("MEDIAN", (operands) -> new Median(operands));
    operatorCreatorMap.put("IF", (operands) -> {
      if (operands.length != 3) 
        throw new IndexOutOfBoundsException();
      return new If(operands[0], operands[1], operands[2]);
    });
    operatorCreatorMap.put("SUMIF", (operands) -> {
      if (operands[0] instanceof IncompleteOperation) {
        return new SumIf((IncompleteOperation) operands[0], Arrays.copyOfRange(operands, 1, operands.length));
      } else {
        throw new RuntimeException("First operand of conditional operator must be incomplete");
      }
    });
    operatorCreatorMap.put("COUNTIF", (operands) -> {
      if (operands[0] instanceof IncompleteOperation) {
        return new CountIf((IncompleteOperation) operands[0], Arrays.copyOfRange(operands, 1, operands.length));
      } else {
        throw new RuntimeException("First operand of conditional operator must be incomplete");
      }
    });
  }

  public DefaultExpressionFactory() {
  }

  @Override
  public Expression createLeaf(Token token) {
    if (token instanceof NumberToken || token instanceof BooleanToken) {
      return new Terminal(new CellValue(token.getLiteral()));
    } else if (token instanceof CellReferenceToken) {
      return new CellReference(token.getLexeme());
    } else {
      // Non-terminal token
      return null;
    }
  }

  @Override
  public Expression createComposite(Token token, Expression... operands) {
    if (token instanceof OperatorToken || token instanceof IdentifierToken) {
      Function<Expression[], Expression> creator = operatorCreatorMap.get(token.getLexeme());
      if (creator == null) {
        throw new ParserException("Unknown operator token: " + token.getLexeme());
      }

      try {
        // Apply the creator function
        return creator.apply(operands);
      } catch (IndexOutOfBoundsException e) {
        throw new ParserException("Operator '" + token.getLexeme() + "' got wrong number of arguments");
      }
    } else {
      // Non-composite token
      return null;
    }
  }

}
