# Design Decisions

Andrew Suyer.
Spreadsheet Application.

> [!TIP]
> This document contains images and is best viewed within a markdown reader, such as that
> on [GitHub](https://github.com/WPI-CS4233-2026C/termproject-asuyer-wpi/blob/milestone3/backend/decisions.md).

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

## Unary operators (milestone 3)

Unary operators are implemented very similarly to arithmetic operators. An abstract
`UnaryOperation` class serves as the base class for all operators which take a single
operand. It defines an `applyOperation` abstract method for subclasses to implement.

```java
protected abstract Double applyOperation(Double operand);
```

Since unary operators always operate on numeric values and return numeric values, the
method argument and return type can be `Double`.

## Cell Observers and automatic updates (milestone 3)

In order to make cells update their value when dependent cells change, the **observer**
pattern was employed.

Two interfaces where created: `CellSubject` and `CellObserver`, each defining the standard
methods that are used with the observer pattern. Since cells depend on other cells, the
`Cell` class implements *both* of these interfaces (i.e., cells are both the subject and
the observer).

A minor modification was made to the `Cell` class to support these methods: it now
maintains a list of "observer" cells which depend on this cell. When the
`notifyObservers()` method is called on a cell, it iterates over this list and calls
`update()` on each of the observers. In the `update()` method, the cell re-evaluates its
expression and updates its value accordingly, then calls `notifyObservers()` to update
cells that depend on it. This last call to `notifyObservers()` is important as it enables
long chains of dependencies (e.g., `A1 -> B3 -> C2 -> ...`). The code block below shows
the relevant additions to the `Cell` class:

```java
public class Cell implements CellSubject, CellObserver {
    // ...

    /**
     * List of cells that depend on (i.e., reference) this cell
     */
    private List<Cell> observers;

    // ...

    @Override
    public void notifyObservers() {
        // Call update on all observers
        observers.stream().forEach(Cell::update);
    }

    // ...

    @Override
    public void update() {
        // Re-evaluate and notify observers of the update
        this.value = expression.evaluate();
        notifyObservers();
    }
}
```

Although the `Cell` implements these subject/observer methods, it does not actually manage
its own dependencies when its expression gets updated. Instead, that is handled by the
`CellUpdateRequest` object, which is discussed in the next section.

## Spreadsheet requests (milestone 3)

To help decouple the `SpreadsheetController` class from the cell related classes, I
employed the **command** pattern to encapsulate spreadsheet requests. The
`SpreadsheetRequest` is the command interface which defines a single `execute()` method.
One command class was created to handle cell updates: `CellUpdateRequest`.

The usage of the `CellUpdateRequest` is rather simple. You give it a cell coordinate and
either a new value or new expression. It will then update the cell value or expression
(depending on which is given) for the cell located at the given coordinates.

Internally, `CellUpdateRequest` follows an algorithm like so:
- Get the cell being updated from the cell coordinate
- If updating the value, simply set the value and call `cell.notifyObservers()`.
- If updating the expression, first determine all the cells that this cell depends on.
- For each of those cells, remove this cell as a dependency
- Then, for the new expression, determine all the cells that this cell with depend on
- For each of those cells, add this cell as a dependency.

In the `SpreadsheetController`, the `postCellGrid()` method was refactored to build a
`CellUpdateRequest` command object and use that to update the cell value.

## Refactored parser (independent study)

The `ExpressionParser` class has been refactored with the following goals in mind:
- Easily support different parsing strategies (shunting yard, recursive descent, etc.)
- Easily extensible with new operators / token types

> [!NOTE] 
> To avoid conflicts with the original parser, the new parser is named
> `ExpressionParser2`. The `ExpressionParser.convertExpression` method has been refactored
> to use the enw parser. If you want to use the old parser, use
> `ExpressionParser.convertExpresison2` instead.

### High-level steps

At a high level, the role of the `ExpressionParser` is to convert expression strings into
`Expression` objects. It does so using a 2-step process:
1. **Lexing**: Converting an expression string into a stream of tokens.
2. **Parsing**: Converting a token stream into an `Expression` object.

To illustrate this process, consider the expression string `"4 + SUM(A1, 9 / 3, B2:C4)"`. 
The lexer converts this string into a list of tokens. Note that multi-character symbols
are grouped together into a single token. The parser then takes this token stream and
builds an `Expression` tree. See the image below.

![High-level-steps](./images/parser/High-level-steps.png)

The lexing and parsing operations are represented with two interfaces: `Lexer` and
`Parser`. The `ExpressionParser` follows the **program to an interface** design principle
and assumes nothing about the details of these steps. The class diagram below illustrates
the high-level design contianing these interfaces.

![High-level-class-diagram](./images/parser/High-level-class-diagram.png)

The following sections discuss the specific `Lexer` and `Parser` implementations that I
created.

### Tokens

Tokens are a single element of an expression, like `+`, `SUM`, `3.14`, and `)`. There are
many different types of tokens, like operators, identifiers, and numbers, that have
different syntactic meanings when they are parsed. For example, an operator token is
expected to appear in between two other tokens. All these tokens types need to implement a
common interface so that they can be handled together. To support this, I created the
`Token` interface, which is defined as follows:

```java
public interface Token {
    /**
     * Returns the string that was used to generate this token
     */
    public String getLexeme();

    /**
     * Returns the value of this token, or null if this token does not have a value
     */
    public Object getLiteral();
}
```

All tokens are created from a sequence of text, known as the lexeme. Some tokens also have
a literal value; for example, number tokens like "3.14" have a numeric value.

My implementation of the parser defines the following token types:
- `OpenParenthesisToken` and `CloseParenthesisToken`: for expressions blocks `( ... )`
- `NumberToken`: for numeric values
- `CellReferenceToken`: for cell references 
- `OperatorToken`: for operators that are surrounded by other tokens
- `IdentifierToken`: for function-like operators
- `SeparatorToken`: separates arguments of a function
- `BooleanToken`: for boolean literals `TRUE` and `FALSE`

This design allows you to create new token types easily by subclassing the `Token`
interface.

### Lexer implementation

I implemented a **maximal munch lexer** to tokenize an input string. The idea behind this
lexing strategy is that the input string is consumed one character at a time, and a token
is created once the longest possible sequence of characters that matches a valid token is
encountered. Read more about it [here](https://en.wikipedia.org/wiki/Maximal_munch).

The `MaximalMunchLexer` class implements the `Lexer` interface and feeds characters one at
a time to a `TokenGenerator` object. The `TokenGenerator` object returns tokens as they
are created, and the `MaximalMunchLexer` accumulates these tokens in a stream. The
interaction between the `MaximalMunchLexer` and the `TokenGenerator` is illustrated below.

![Maximal-munch-illustration](./images/parser/Maximal-munch-illustration.png)

`TokenGenerator` is an interface, which means concrete implementations can support certain
token types. If you want to support new tokens, then you need only modify the concrete
class without touching the `MaximalMunchLexer`. I provide a `DefaultTokenGenerator`
implementation which supports all the token types required for this project.

![Maximal-munch-class-diagram](./images/parser/Maximal-munch-class-diagram.png)

### Parser implementation

I created two implementations of the `Parser` interface: `ShuntingYardParser` and
`RecursiveDescentParser`. For former is essentially a recreation of the existing
`ExpressionParser` provided with the starter code. The latter is a more advanced parser
based off of context-free grammar in Backus-Normal-Form (BNF).

Since an explanation for the Shunting Yard algorithm is already provided in the starter
code, I will not explain it much here. You can also read
[here](https://en.wikipedia.org/wiki/Shunting_yard_algorithm) for an explanation of the
algorithm.

My `RecursiveDescentParser` implementation is heavily inspired by 
[this](https://craftinginterpreters.com/parsing-expressions.html) article. I recommend
reading that for an in-depth explanation of how this parsing strategy works. I will
provide a simplified explanation here.

The first step in creating a recursive descent parser is defining a grammar for the
language being parsed (in our case, spreadsheet expressions). The grammar has to be
defined in a way that is **unambiguous** as to avoid infinite recursion. The grammar which
I used is shown below:

```bnf
expression     -> logical ;
logical        -> equality ( ( "&&" | "||" ) equality )* ;
equality       -> comparison ( ( "!=" | "==" ) comparison )* ;
comparison     -> term ( ( ">" | ">=" | "<" | "<=" ) term )* ;
term           -> factor ( ( "-" | "+" ) factor )* ;
factor         -> unary ( ( "/" | "*" ) unary )* ;

unary          -> ( "++" | "--" | "!" ) unary
                | primary ;

primary        -> NUMBER 
                | "TRUE" 
                | "FALSE"
                | STRING NUMBER ( ":" STRING NUMBER )?                  // cell reference
                | "(" expression ")"
                | functionCall

functionCall   -> STRING "(" expression ( "," expression )* ")" ;
```

Notice that each production corresponds to a certain precedence level. The productions
lower down in the list have higher precedence. The highest precedence tokens are numbers,
booleans, cell references, function calls, and expressions surrounded in parentheses.

In code, each production rule becomes a method, each `( ... )*` becomes a loop, and each
`|` or `( ... )?` becomes an if statement. By looking at the code, you will be able to see
the similarity with the grammar.

When it comes to the actual construction of `Expression` nodes, I defined the
`ExpressionFactory` interface, which defines factory methods for creating leaf and
composite nodes from a `Token`. This decouples the `RecursiveDescentParser` from the
entire `Expression` hierarchy, which means new `Expression` node types can be created
without touching the `RecursiveDescentParser`. I provide a `DefaultTokenFactory`
implementation which supports all the expression node types required for this project.

![Recursive-descent-class-diagram](./images/parser/Recursive-descent-class-diagra.png)

## Logical, Incomplete, and Conditional operators (independent study)

In addition to refactoring the parser, I added support for three new types of operators:
- `LogicalOperation`: a type of aggregate operator that always returns a boolean
    - I implemented: `&&`, `||`, `!`, `==`, `!=`, `<`, `>`, `<=`, `>=`
- `IncompleteOperation`: an operator that is missing one or more operands
- `ConditionalOperation`: an aggregate that applies to operands that satisfy a condition

`LogicalOperation`'s are implemented similarly to `ArithmeticOperation` and
`ArithmeticOperation`, so an explanation is omitted here.

An `IncompleteOperation` represents an operator that has not been fully created. For
example, `"4 < "` is an incomplete less-than operator. These operators cannot be evaluated
(calling `evaluate()` will throw an exception); instead, they must be "completed" with the
missing operand(s). For example, the previous incomplete expression can be completed with
the value `A2` as `"4 < A2"`, which is a regular less-than operation.

The `IncompleteOperation` class defines an abstract `complete` method to accomplish this
"completing" action. It takes in a list of missing operands and returns a completed
`Expression`. In general, there will be a complete version of each incomplete operation
(e.g., `IncompleteEqualTo` and `EqualTo`).

```java
public abstract Expression complete(Expression... operands);
```

As an example of what an implementation of this method would look like, consider the
`IncompleteLessThan` class:

```java
class IncompleteLessThan extends IncompleteOperation {
    // ...

    @Override
    public Expression complete(Expression... operands) {
        if (operands.length != 1) {
            throw new RuntimeException("Expected 1 operand to complete < operator");
        }
        Expression left = getOperands().get(0);
        Expression right = operands[0];
        return new LessThan(left, right);
    }

    // ...
}
```

To understand why these incomplete operators are useful, we must introduce the
`ConditionalOperation`. These are functions like `SUMIF` and `COUNTIF` in your typical
spreadsheet application. They apply an operation to a set of operands that satisfy a given
condition. For example, `COUNTIF(1 ==, A1:A5, B2)` would count those cells in the range
`A1:A5` and `B2` that are equal to 1.

The first argument to a conditional operator *must* be an `IncompleteOperation`. During
evaluation, the incomplete operation is completed with each of the operands and tested to
see if it is truthy. Only those that are truthy are considered when applying the
operation. Similar to [[#Aggregate operators (milestone 2)|aggregate operators]], cell
groups are expanded as individual cells.

To give a complete example, the conditional operation:

```
COUNTIF(1 ==, A1:A5, B2)
```

is first expanded as:

```
COUNTIF(1 ==, A1, A2, A3, A4, A5, B2)
```

Then, the incomplete equal-to is completed with each of those operands, like `1 == A1`, 
`1 == A2`, etc.. Those operands for which the completed expression evaluates to true are
kept. For the sake of our example, suppose the cells `A2` and `B2` have the value 1. This
means we will effectively get the operation:

```
COUNT(A2, B2)
```


