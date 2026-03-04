/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import spreadsheet.Model.Parser.DefaultTokenGenerator;
import spreadsheet.Model.Parser.Token;
import spreadsheet.Model.Parser.Tokens.*;

public class DefaultTokenGeneratorTest {

  public static final char ETX = '\003'; // end of text character

  private DefaultTokenGenerator generator;
  private Token token;

  @BeforeEach
  public void setup() {
    generator = new DefaultTokenGenerator();
    token = null;
  }

  @Test
  public void empty() {
    token = generator.feed(ETX);
    assertNull(token);
  }

  @Test
  public void unknownCharacter() {
    assertNull(generator.feed('$'));
    token = generator.feed(ETX);
    assertNull(token);
  }

  // Test of single character tokens

  @Test
  public void openParenthesisTest() {
    token = generator.feed('(');
    assertNull(token);
    token = generator.feed(ETX);
    assertTrue(token instanceof OpenParenthesisToken);
    assertEquals("(", token.getLexeme());
  }

  @Test
  public void closeParenthesisTest() {
    token = generator.feed(')');
    assertNull(token);
    token = generator.feed(ETX);
    assertTrue(token instanceof CloseParenthesisToken);
  }

  @Test
  public void plusOperatorTest() {
    token = generator.feed('+');
    assertNull(token);
    token = generator.feed(ETX);
    assertTrue(token instanceof OperatorToken);
  }

  @Test
  public void minusOperatorTest() {
    token = generator.feed('-');
    assertNull(token);
    token = generator.feed(ETX);
    assertTrue(token instanceof OperatorToken);
  }

  @Test
  public void starOperatorTest() {
    token = generator.feed('*');
    assertNull(token);
    token = generator.feed(ETX);
    assertTrue(token instanceof OperatorToken);
  }

  @Test
  public void slashOperatorTest() {
    token = generator.feed('/');
    assertNull(token);
    token = generator.feed(ETX);
    assertTrue(token instanceof OperatorToken);
  }

  @Test
  public void commaSeparatorTest() {
    token = generator.feed(',');
    assertNull(token);
    token = generator.feed(ETX);
    assertTrue(token instanceof SeparatorToken);
  }


  // Test of numbers

  @Test
  public void numberTest123() {
    assertNull(generator.feed('1'));
    assertNull(generator.feed('2'));
    assertNull(generator.feed('3'));
    token = generator.feed(ETX);
    assertTrue(token instanceof NumberToken);
    assertEquals(123d, token.getLiteral());
  }

  @Test
  public void negativeInteger() {
    assertNull(generator.feed('-'));
    assertNull(generator.feed('1'));
    assertNull(generator.feed('3'));
    token = generator.feed(ETX);
    assertTrue(token instanceof NumberToken);
    assertEquals(-13d, token.getLiteral());
  }

  @Test
  public void positiveDecimal() {
    assertNull(generator.feed('1'));
    assertNull(generator.feed('.'));
    assertNull(generator.feed('2'));
    assertNull(generator.feed('3'));
    token = generator.feed(ETX);
    assertTrue(token instanceof NumberToken);
    assertEquals(1.23, token.getLiteral());
  }

  @Test
  public void positveStartsWithDecimalPoint() {
    assertNull(generator.feed('.'));
    assertNull(generator.feed('0'));
    assertNull(generator.feed('4'));
    token = generator.feed(ETX);
    assertTrue(token instanceof NumberToken);
    assertEquals(.04, token.getLiteral());
  }

  @Test
  public void negativeDecimal() {
    assertNull(generator.feed('-'));
    assertNull(generator.feed('1'));
    assertNull(generator.feed('.'));
    assertNull(generator.feed('4'));
    token = generator.feed(ETX);
    assertTrue(token instanceof NumberToken);
    assertEquals(-1.4, token.getLiteral());
  }

  @Test
  public void negativeStartsWithDecimalPoint() {
    assertNull(generator.feed('-'));
    assertNull(generator.feed('.'));
    assertNull(generator.feed('2'));
    assertNull(generator.feed('5'));
    token = generator.feed(ETX);
    assertTrue(token instanceof NumberToken);
    assertEquals(-.25, token.getLiteral());
  }

  // Test numbers with minus operator

  @Test
  public void minusExpression1() {
    // 1.5-47 should become (1.5) (-) (47), not (1.5) (-47)
    assertNull(generator.feed('1'));
    assertNull(generator.feed('.'));
    assertNull(generator.feed('5'));
    token = generator.feed('-');
    assertTrue(token instanceof NumberToken);
    token = generator.feed('4');
    assertTrue(token instanceof OperatorToken);
    assertNull(generator.feed('7'));
    token = generator.feed(ETX);
    assertTrue(token instanceof NumberToken);
  }

  @Test
  public void minusExpression2() {
    // 1.5+-47 should become (1.5) (+) (-47), not (1.5) (+) (-) (47)
    assertNull(generator.feed('1'));
    assertNull(generator.feed('.'));
    assertNull(generator.feed('5'));
    token = generator.feed('+');
    assertTrue(token instanceof NumberToken);
    token = generator.feed('-');
    assertTrue(token instanceof OperatorToken);
    assertNull(generator.feed('4'));
    assertNull(generator.feed('7'));
    token = generator.feed(ETX);
    assertTrue(token instanceof NumberToken);
  }

  @Test
  public void minusExpression3() {
    // 1.5-(2+2)
    assertNull(generator.feed('1'));
    assertNull(generator.feed('.'));
    assertNull(generator.feed('5'));
    token = generator.feed('-');
    assertTrue(token instanceof NumberToken);
    token = generator.feed('(');
    assertTrue(token instanceof OperatorToken);
    token = generator.feed('2');
    assertTrue(token instanceof OpenParenthesisToken);
    token = generator.feed('+');
    assertTrue(token instanceof NumberToken);
    token = generator.feed('2');
    assertTrue(token instanceof OperatorToken);
    token = generator.feed(')');
    assertTrue(token instanceof NumberToken);
    token = generator.feed(ETX);
    assertTrue(token instanceof CloseParenthesisToken);
  }

  @Test
  public void minusExpression4() {
    // 1.5--3 should become (1.5) (-) (-3)
    assertNull(generator.feed('1'));
    assertNull(generator.feed('.'));
    assertNull(generator.feed('5'));
    token = generator.feed('-');
    assertTrue(token instanceof NumberToken);
    token = generator.feed('-');
    assertTrue(token instanceof OperatorToken);
    assertNull(generator.feed('3'));
    token = generator.feed(ETX);
    assertTrue(token instanceof NumberToken);
  }


  // Test of cell reference tokens

  @Test
  public void singleCellReferenceWithSingleNumber() {
    assertNull(generator.feed('A'));
    assertNull(generator.feed('1'));
    token = generator.feed(ETX);
    assertTrue(token instanceof CellReferenceToken);
  }

  @Test
  public void singleCellReferenceWithManyNumbers() {
    assertNull(generator.feed('A'));
    assertNull(generator.feed('1'));
    assertNull(generator.feed('2'));
    token = generator.feed(ETX);
    assertTrue(token instanceof CellReferenceToken);
  }

  @Test
  public void singleCellReferenceWithManyLetters() {
    assertNull(generator.feed('A'));
    assertNull(generator.feed('D'));
    assertNull(generator.feed('1'));
    assertNull(generator.feed('2'));
    token = generator.feed(ETX);
    assertTrue(token instanceof CellReferenceToken);
  }

  // Test of identifier tokens

  @Test
  public void identifierToken() {
    assertNull(generator.feed('F'));
    assertNull(generator.feed('U'));
    assertNull(generator.feed('N'));
    assertNull(generator.feed('C'));
    token = generator.feed(ETX);
    assertTrue(token instanceof IdentifierToken);
  }

  @Test
  public void identifierFollowedByOperator() {
    assertNull(generator.feed('V'));
    assertNull(generator.feed('A'));
    assertNull(generator.feed('R'));
    token = generator.feed('+');
    assertTrue(token instanceof IdentifierToken);
    token = generator.feed(ETX);
    assertTrue(token instanceof OperatorToken);
  }
  
  @Test
  public void identifierFollowedByOpenParenthesis() {
    assertNull(generator.feed('S'));
    assertNull(generator.feed('U'));
    assertNull(generator.feed('M'));
    token = generator.feed('(');
    assertTrue(token instanceof IdentifierToken);
    token = generator.feed(ETX);
    assertTrue(token instanceof OpenParenthesisToken);
  }
  
  @Test
  public void cellReferenceNotToBeConfusedWithIdentifier() {
    // "SUM4" is technically a cell reference since it ends with a number
    assertNull(generator.feed('S'));
    assertNull(generator.feed('U'));
    assertNull(generator.feed('M'));
    assertNull(generator.feed('4'));    // <-- cell references end with numbers
    token = generator.feed('(');        // <-- despite having a ( afterwards
    assertTrue(token instanceof CellReferenceToken);
    token = generator.feed(ETX);
    assertTrue(token instanceof OpenParenthesisToken);
  }


  @Test
  public void trueToken() {
    assertNull(generator.feed('T'));
    assertNull(generator.feed('R'));
    assertNull(generator.feed('U'));
    assertNull(generator.feed('E'));
    token = generator.feed(ETX);
    assertInstanceOf(BooleanToken.class, token);
  }

  @Test
  public void falseToken() {
    assertNull(generator.feed('F'));
    assertNull(generator.feed('A'));
    assertNull(generator.feed('L'));
    assertNull(generator.feed('S'));
    assertNull(generator.feed('E'));
    token = generator.feed(ETX);
    assertInstanceOf(BooleanToken.class, token);
  }

  @Test
  public void ifTrue() {
    // IF(TRUE,
    assertNull(generator.feed('I'));
    assertNull(generator.feed('F'));
    token = generator.feed('(');
    assertInstanceOf(IdentifierToken.class, token);
    token = generator.feed('T');
    assertInstanceOf(OpenParenthesisToken.class, token);
    assertNull(generator.feed('R'));
    assertNull(generator.feed('U'));
    assertNull(generator.feed('E'));
    token = generator.feed(',');
    assertInstanceOf(BooleanToken.class, token);
    token = generator.feed(ETX);
    assertInstanceOf(SeparatorToken.class, token);
  }
  
  @Test
  public void notOperator() {
    assertNull(generator.feed('!'));
    token = generator.feed(ETX);
    assertInstanceOf(OperatorToken.class, token);
  }
  
  @Test
  public void andOperator() {
    assertNull(generator.feed('&'));
    assertNull(generator.feed('&'));
    token = generator.feed(ETX);
    assertInstanceOf(OperatorToken.class, token);
  }
  
  @Test
  public void orOperator() {
    assertNull(generator.feed('|'));
    assertNull(generator.feed('|'));
    token = generator.feed(ETX);
    assertInstanceOf(OperatorToken.class, token);
  }

  @Test
  public void equalsOperator() {
    assertNull(generator.feed('='));
    assertNull(generator.feed('='));
    token = generator.feed(ETX);
    assertInstanceOf(OperatorToken.class, token);
  }

  @Test
  public void notEqualsOperator() {
    assertNull(generator.feed('!'));
    assertNull(generator.feed('='));
    token = generator.feed(ETX);
    assertInstanceOf(OperatorToken.class, token);
  }

  @Test
  public void greaterThanOrEqualToOperator() {
    assertNull(generator.feed('>'));
    assertNull(generator.feed('='));
    token = generator.feed(ETX);
    assertInstanceOf(OperatorToken.class, token);
  }

  @Test
  public void lessThanOrEqualToOperator() {
    assertNull(generator.feed('<'));
    assertNull(generator.feed('='));
    token = generator.feed(ETX);
    assertInstanceOf(OperatorToken.class, token);
  }

  @Test
  public void greaterThanOperator() {
    assertNull(generator.feed('>'));
    token = generator.feed(ETX);
    assertInstanceOf(OperatorToken.class, token);
  }

  @Test
  public void lessThanOperator() {
    assertNull(generator.feed('<'));
    token = generator.feed(ETX);
    assertInstanceOf(OperatorToken.class, token);
  }
}
