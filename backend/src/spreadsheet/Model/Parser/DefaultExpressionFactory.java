/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.Addition;
import spreadsheet.Model.Expression.And;
import spreadsheet.Model.Expression.Ave;
import spreadsheet.Model.Expression.CellReference;
import spreadsheet.Model.Expression.Count;
import spreadsheet.Model.Expression.CountA;
import spreadsheet.Model.Expression.Division;
import spreadsheet.Model.Expression.EqualTo;
import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Expression.GreaterThan;
import spreadsheet.Model.Expression.GreaterThanOrEqualTo;
import spreadsheet.Model.Expression.If;
import spreadsheet.Model.Expression.LessThan;
import spreadsheet.Model.Expression.LessThanOrEqualTo;
import spreadsheet.Model.Expression.Multiplication;
import spreadsheet.Model.Expression.Not;
import spreadsheet.Model.Expression.NotEqualTo;
import spreadsheet.Model.Expression.Or;
import spreadsheet.Model.Expression.Subtraction;
import spreadsheet.Model.Expression.Sum;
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
    operatorCreatorMap.put("!", (operands) -> new Not(operands[0]));
    operatorCreatorMap.put("&&", (operands) -> new And(operands[0], operands[1]));
    operatorCreatorMap.put("||", (operands) -> new Or(operands[0], operands[1]));
    operatorCreatorMap.put(">", (operands) -> new GreaterThan(operands[0], operands[1]));
    operatorCreatorMap.put("<", (operands) -> new LessThan(operands[0], operands[1]));
    operatorCreatorMap.put(">=", (operands) -> new GreaterThanOrEqualTo(operands[0], operands[1]));
    operatorCreatorMap.put("<=", (operands) -> new LessThanOrEqualTo(operands[0], operands[1]));
    operatorCreatorMap.put("==", (operands) -> new EqualTo(operands[0], operands[1]));
    operatorCreatorMap.put("!=", (operands) -> new NotEqualTo(operands[0], operands[1]));
    operatorCreatorMap.put("SUM", (operands) -> new Sum(operands));
    operatorCreatorMap.put("COUNT", (operands) -> new Count(operands));
    operatorCreatorMap.put("COUNTA", (operands) -> new CountA(operands));
    operatorCreatorMap.put("AVE", (operands) -> new Ave(operands));
    operatorCreatorMap.put("IF", (operands) -> new If(operands[0], operands[1], operands[2]));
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

      // TODO: surround in try/catch with IndexOutOfBounds. If error, operator token
      // expected n arguments

      // Apply the creator function
      return creator.apply(operands);
    } else {
      // Non-composite token
      return null;
    }
  }

}
