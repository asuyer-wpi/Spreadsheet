/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import spreadsheet.Model.Parser.DefaultTokenGenerator;
import spreadsheet.Model.Parser.Token2;
import spreadsheet.Model.Parser.Tokens.*;

public class DefaultTokenGeneratorTest {

  public static final char ETX = '\003';    // end of text character

  private DefaultTokenGenerator generator;
  private Token2 token;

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
  
}
