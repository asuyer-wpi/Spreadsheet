/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser.Tokens;

import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Expression.CountA;
import spreadsheet.Model.Parser.Token;

public class CountAToken extends Token {

  public CountAToken() {
    super(TokenCategory.FunctionLike);
  }

  @Override
  public Expression asExpression(Expression... operands) {
    return new CountA(operands);
  }

}
