/*
 * Copyright (C) 2025
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

/**
 * A property of operators that describes what order they are evaluated in when
 * multiple of the same operator are chained together (e.g., {@code 10 + 2 + 3}
 * is evaluated left-to-right, so it is left associative).
 */
public enum Associativity {
  Left,
  Right,
  None,
}
