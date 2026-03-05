/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser.Tokens;

import spreadsheet.Model.Parser.Token;

public class CloseParenthesisToken implements Token {

  private final String lexeme;

  public CloseParenthesisToken(String lexeme) {
    this.lexeme = lexeme;
  }

  @Override
  public String getLexeme() {
    return lexeme;
  }

  @Override
  public Object getLiteral() {
    return null;
  }

}
