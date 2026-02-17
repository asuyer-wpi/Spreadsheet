# Design Decisions

Andrew Suyer.
Spreadsheet Application.

## Expressions (milestone 1)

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

## Supporting Cell References (milestone 2)

In an expression, you can reference other cells by their position string (e.g., "B5"). You
can also reference groups of cells by specifying a cell range (e.g., "B5:D12"). In order
to support this in an expression, I created a new leaf node called `CellReference`.

Internally, a `CellReference` node keeps track of the cell (or cells) that it references
by storing the **coordinate(s)** of the referenced cell(s). When you call `evaluate()` on
a `CellReference`, it will obtain the current value(s) of the referenced cell(s) through
the `CellRepository`. If the `CellReference` only references a *single* cell, then it will
return the `CellValue` of that cell. If the `CellReference` references *many* cells (i.e.,
a cell group), then it will return a `CellValue` containing a list of `CellValues`
corresponding to the values of each of the referenced cells.

When it comes to cell group references like "B5:D12", these are not a supported operand
for all operation types, namely arithmetic operations. For example, it is not valid to
evaluate an expression "=5 + B5:D12". It is, however, valid to have single cell references
inside arithmetic expressions (e.g., "=5 + B5"). This is why `CellReference.evaluate()`
returns the value of the referenced cell directly (as opposed to a `CellValue` containing
a list of one `CellValue`) if it references just a single cell: so that it can be
converted into a double using the `CellValue.asDouble()` method.

### Where is CellComponent?

The rubric for this milestone suggests that we should use the composite pattern and create
a `CellComponent` interface for the existing `Cell` class and a new `CellGroup` class
(which would reference other `Cell`'s). However, I chose **not** to do this for a few
reasons.

First, using the composite pattern would seem to suggest that cell groups can be nested
inside cell groups, like "B5:(D6:F12)", which obviously makes no sense. I think of a cell
group as being a distinct entity that stores a list of cells.

Second, a cell group only exists in the context of an expression. As far as I can see, a
cell group would never exist in the `CellRepository` in place of a regular `Cell` unless
we added support for merged cells.

Instead of unifying single cell references and cell group references at the cell-level, I
chose to unify them at the expression-level with the `CellReference` class. During
parsing, "B5" and "B5:D12" will both be represented as a `CellReference` node.


## Aggregate operators (milestone 2)

Implementing aggregate operators was very similar to implementing arithmetic operators.
An abstract `AggregateOpeartion` class serves as a super class for all aggregate
operators. It provides the following abstract method for subclasses to implement to apply
themselves (similar to `applyOperation()` in `ArithmeticOperation`):

```java
protected abstract CellValue applyOperation(List<CellValue> operandValues);
```

Evaluating aggregate operators is slightly interesting when cell group references are
involved. To make things simpler, `AggregateOperation` will pre-evaluate all operands and
expand cell groups before calling passing them to `applyOperation()`. This means that
expressions like

```
SUM(A1:C3)
```

will effectively be treated as

```
SUM(A1, A2, A3, B1, B2, B3, C1, C2, C3)
```

from the perspective of concrete `AggregateOperation`'s. This means they do not have to
worry at all about cell groups and instead treat everything like a single cell reference.






