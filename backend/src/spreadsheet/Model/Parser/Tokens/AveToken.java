/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser.Tokens;

import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Expression.Ave;
import spreadsheet.Model.Parser.Token;

public class AveToken extends Token {

  public AveToken() {
    super(TokenCategory.FunctionLike);
  }

  @Override
  public Expression asExpression(Expression... operands) {
    return new Ave(operands);
  }

}
