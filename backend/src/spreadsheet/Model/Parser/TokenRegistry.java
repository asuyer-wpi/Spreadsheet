/*
 * Copyright (C) 2025
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

public interface TokenRegistry {

  /**
   * Returns true if {@code lexeme} matches a known token in the registry and
   * false otherwise.
   */
  boolean matches(String lexeme);

  /**
   * Returns a {@code Token} matching the given {@code lexeme}, or throws a
   * {@code RuntimeException} if the {@code lexeme} doesn't match a known
   * token in the registry.
   */
  Token match(String lexeme);
}
