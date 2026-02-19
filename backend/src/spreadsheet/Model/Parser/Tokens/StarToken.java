/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser.Tokens;

import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Expression.Multiplication;
import spreadsheet.Model.Parser.Token;

public class StarToken extends Token {

  public StarToken() {
    super(TokenCategory.Operator, Associativity.Left, 2);
  }

  @Override
  public Expression asExpression(Expression... operands) {
    if (operands.length != 2) {
      throw new IllegalArgumentException("Star operator must have exactly 2 operands");
    }
    return new Multiplication(operands[0], operands[1]);
  }

}
