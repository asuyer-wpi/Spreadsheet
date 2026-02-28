/*
 * Copyright (C) 2025
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Cell;

public interface CellSubject {

  /**
   * Adds {@code cell} as an observer of this Cell so that it will be updated when
   * this cell changes.
   */
  public void addObserverCell(Cell cell);

  /**
   * Removes {@code cell} as an observer of this Cell so that it wont be updated
   * when this cell changes.
   */
  public void removeObserverCell(Cell cell);

  /**
   * Notifies all observer cells about a change to this Cell.
   */
  public void notifyObservers();

}
