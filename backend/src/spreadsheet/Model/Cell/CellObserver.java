/*
 * Copyright (C) 2025
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Cell;

public interface CellObserver {

  /**
   * Triggers this Cell to re-evaluate its value (due to a dependent cell being updated)
   */
  public void update();

}
