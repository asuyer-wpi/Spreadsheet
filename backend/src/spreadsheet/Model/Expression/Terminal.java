/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.ArrayList;

import spreadsheet.Model.Cell.CellValue;

/**
 * Terminal node in an expression representing a constant value
 */
public class Terminal implements Expression {

  private CellValue value;

  public Terminal(CellValue value) {
    this.value = value;
  }

  @Override
  public CellValue evaluate() {
    return value;
  }

  @Override
  public void addOperand(Expression... expression) {
    throw new UnsupportedOperationException("Terminal nodes do not have operands");
  }

  @Override
  public ArrayList<Expression> getOperands() {
    throw new UnsupportedOperationException("Terminal nodes do not have operands");
  }

  @Override
  public String toString() {
    return value.toString();
  }
}
