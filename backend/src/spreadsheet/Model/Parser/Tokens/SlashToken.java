/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser.Tokens;

import spreadsheet.Model.Expression.Division;
import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Parser.Token;

public class SlashToken extends Token {

  public SlashToken() {
    super(TokenCategory.Operator, Associativity.Left, 2);
  }

  @Override
  public Expression asExpression(Expression... operands) {
    if (operands.length != 2) {
      throw new IllegalArgumentException("Slash operator must have exactly 2 operands");
    }
    return new Division(operands[0], operands[1]);
  }

}
