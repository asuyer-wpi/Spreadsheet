/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.List;
import spreadsheet.Model.Cell.CellValue;

public class GreaterThanOrEqualTo extends LogicalOperation {

  public GreaterThanOrEqualTo(Expression left, Expression right) {
    super(left, right);
  }

  @Override
  protected boolean test(List<CellValue> operandValues) {
    return operandValues.get(0).asDouble() >= operandValues.get(1).asDouble();
  }

  @Override
  public String toString() {
    return getOperands().get(0).toString() + " >= " + getOperands().get(1).toString();
  }
}
