/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser.Tokens;

import spreadsheet.Model.Parser.Token;

public class OpenParenthesisToken implements Token {

  private final String lexeme;

  public OpenParenthesisToken(String lexeme) {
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
