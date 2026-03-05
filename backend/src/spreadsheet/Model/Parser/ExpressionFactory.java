/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

package spreadsheet.Model.Parser;

import spreadsheet.Model.Expression.Expression;

public interface ExpressionFactory {

  /**
   * Constructs a leaf {@code Expression} corresponding to {@code token}.
   */
  Expression createLeaf(Token token);

  /**
   * Constructs a composite {@code Expression} corresponding to {@code token} with
   * the provided {@code operands}.
   */
  Expression createComposite(Token token, Expression... operands);

}
