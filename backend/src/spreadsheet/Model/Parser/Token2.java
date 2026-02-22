/*
 * Copyright (C) 2025
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

public interface Token2 {

  /**
   * Returns the string that was used to generate this token
   */
  public String getLexeme();

  /**
   * Returns the value of this token, or null if this token does not have a value
   */
  public Object getLiteral();

}
