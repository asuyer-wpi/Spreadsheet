/*
 * Copyright (c) 2026 Sakire Arslan Ay
 *
 * This file was developed for educational purposes as part of CS4233:
 * Object-Oriented Analysis & Design at Worcester Polytechnic Institute.
 *
 * All rights reserved. Redistribution and modification outside the scope
 * of this course are not permitted without prior written permission.
 */
package spreadsheet.Model.Cell;

import java.util.List;
import java.util.ArrayList;

import spreadsheet.Model.Expression.Expression;

/**
 * Cell class representing a single cell in the spreadsheet.
 */
public class Cell implements CellSubject, CellObserver {
  /*
   * The current value of the cell, either a constant or the result of evaluating
   * its expression
   * if the expression of the cell is not null, then "value" holds the value the
   * expression evaluates to.
   */
  private CellValue value = null;
  /*
   * expression is the expression assigned to the cell, if any
   * if the cell is assigned a constant value, expression will be null.
   */
  private Expression expression;

  /**
   * List of cells that depend on (i.e., reference) this cell
   */
  private List<Cell> observers;

  public Cell(CellValue value) {
    this.value = value;
    observers = new ArrayList<>();
  }

  public CellValue getCellValue() {
    return this.value;
  }

  /**
   * Updates this Cells value to {@code newValue} and notifies any observers of
   * the change.
   */
  public CellValue setCellValue(CellValue newValue) {
    this.expression = null;
    this.value = newValue;
    // notifyObservers();
    return this.value;
  }

  /*
   * --------------------------------------------------------
   * EXPRESSION METHODS
   * --------------------------------------------------------
   */

  /**
   * Updates this Cells expression to {@code expression} and notifies any
   * observees of the change
   */
  public void setExpression(Expression expression) {
    this.expression = expression;
    this.value = expression.evaluate();
    // notifyObservers();
  }

  public Expression getExpression() {
    return this.expression;
  }

  // Observer and Subject methods

  @Override
  public void update() {
    // Re-evaluate and notify observers of the update
    if (expression != null) {
      this.value = expression.evaluate();
      notifyObservers();
    }
  }

  @Override
  public void addObserverCell(Cell cell) {
    observers.add(cell);
  }

  @Override
  public void removeObserverCell(Cell cell) {
    observers.remove(cell);
  }

  @Override
  public void notifyObservers() {
    // Call update on all observers
    observers.stream().forEach(Cell::update);
  }
}
