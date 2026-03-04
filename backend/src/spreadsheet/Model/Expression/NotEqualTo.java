/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Expression;

import java.util.List;
import spreadsheet.Model.Cell.CellValue;

public class NotEqualTo extends LogicalOperation {

  public NotEqualTo(Expression left, Expression right) {
    super(left, right);
  }

  @Override
  protected boolean test(List<CellValue> operandValues) {
    return !operandValues.get(0).equals(operandValues.get(1));
  }

  @Override
  public String toString() {
    return getOperands().get(0).toString() + " != " + getOperands().get(1).toString();
  }
}
