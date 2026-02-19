/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser.Tokens;

import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Expression.Sum;
import spreadsheet.Model.Parser.Token;

public class SumToken extends Token {

  public SumToken() {
    super(TokenCategory.FunctionLike);
  }

  @Override
  public Expression asExpression(Expression... operands) {
    return new Sum(operands);
  }

}
