/*
 * Copyright (C) 2025
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

/**
 * Converts expression strings into {@code TokenStream}s.
 */
public interface Lexer {

  /**
   * Converts an {@code input} string into a stream of Tokens
   */
  public TokenStream tokenize(String input);

}
