/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

/**
 * Represents an exception during the process of parsing an expression
 */
public class ParserException extends RuntimeException {

  public ParserException(String message) {
    super(message);
  }

}
