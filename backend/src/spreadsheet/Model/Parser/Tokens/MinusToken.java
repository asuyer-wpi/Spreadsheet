/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser.Tokens;

import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Expression.Subtraction;
import spreadsheet.Model.Parser.Token;

public class MinusToken extends Token {

  public MinusToken() {
    super(TokenCategory.Operator, Associativity.Left, 1);
  }

  @Override
  public Expression asExpression(Expression... operands) {
    if (operands.length != 2) {
      throw new IllegalArgumentException("Minus operator must have exactly 2 operands");
    }
    return new Subtraction(operands[0], operands[1]);
  }

}
