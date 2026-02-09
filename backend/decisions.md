# Design Decisions

Andrew Suyer.
Spreadsheet Application.

## Expressions

Expressions are represented as a tree structure using the **composite** pattern. The
`Expression` interface unifies different types of nodes in the expression tree.

The `Terminal` class represents a leaf in the expression tree, which can be a numeric
constant (or any other possible cell value). It implements the `evaluate()` method and
provides error implementations for the other operand-related methods (i.e., throws
`UnsupportedOperationException`).

The `Operation` class encapsulates any type of composite node. It keeps a list of child
nodes and implements the `addOperand()` and `getExpressions()` methods. This class will
serve as a super class for arithmetic operations and aggregate operations.

A special type of `Operation` is `ArithmeticOperation` which has exactly 2 operands. This
class implements the `evaluate()` method, handling the evaluation of the left and right
nodes and the unboxing of `CellValue`'s. `ArithmeticOperation` also defines an abstract
method with the following signature:

```java
protected abstract Double applyOperation(Double left, Double right);
```

This method is called inside the `evaluate()` method with the result of the left- and
right-evaluations passed as the `left` and `right` arguments.

Concrete arithmetic operations like `Addition`, `Subtraction`, etc., need only implement
this method, which makes it very easy to add new operations. For example, `Addition` is
implemented as follows:

```java
protected abstract Double applyOperation(Double left, Double right) {
  return left + right;
}
```


