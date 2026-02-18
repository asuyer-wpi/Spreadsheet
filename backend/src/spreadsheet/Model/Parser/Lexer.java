/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

public class Lexer {

  public Lexer() {

  }

  /**
   * Lexes the longest matching token from the start of {@code input} ignoring
   * leading whitespace. The lexeme is removed from the start of {@code input} and
   * the corresponding {@code Token} is returned. If the start of {@code input}
   * doesn't match any known tokens, or it is empty, then {@code input} is not
   * modified and {@code null} is returned.
   *
   */
  public Token tokenizeNext(StringBuilder input) {
    // Remove leading whitespace
    while (input.length() > 0 && Character.isWhitespace(input.charAt(0))) {
      input.deleteCharAt(0);
    }

    // Return null for empty input
    if (input.length() == 0) {
      return null;
    }

    char front = input.charAt(0);
    Token token;

    switch (front) {
      case '(':
        token = new LeftParenthesisToken();
        break;
      case ')':
        token = new RightParenthesisToken();
        break;
      case ',':
        token = new CommaToken();
        break;
      default:
        token = null;
        break;
    }

    if (token != null) {
      input.deleteCharAt(0);
    }

    return token;
  }

}
