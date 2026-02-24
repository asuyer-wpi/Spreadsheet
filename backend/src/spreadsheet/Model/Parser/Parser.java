/*
 * Copyright (C) 2025
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

import spreadsheet.Model.Expression.Expression;

public interface Parser {

  /**
   * Builds an {@code Expression} tree from the {@code stream} of tokens. Throws a
   * {@code ParserException} if there is an error during the parsing.
   */
  public Expression parse(TokenStream stream) throws ParserException;

}
