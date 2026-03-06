/*
 * Copyright (C) 2026
 * Created by asuyer-wpi, asuyer@wpi.edu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Parser.DefaultExpressionFactory;
import spreadsheet.Model.Parser.DefaultTokenProperties;
import spreadsheet.Model.Parser.Parser;
import spreadsheet.Model.Parser.ShuntingYardParser;
import spreadsheet.Model.Parser.Token;
import spreadsheet.Model.Parser.TokenStream;
import spreadsheet.Model.Parser.Tokens.NumberToken;
import spreadsheet.Model.Parser.Tokens.OperatorToken;


public class ShuntingYardParserTest {

  private Parser parser;
  private TokenStream stream;

  private void appendToken(Token token) {
    stream.append(token);
  }

  @BeforeEach
  public void setup() {
    parser = new ShuntingYardParser(
      new DefaultTokenProperties(),
      new DefaultExpressionFactory()
    );
    stream = new TokenStream();
  }

  @Test
  public void testTest() {
    appendToken(new NumberToken("10"));
    appendToken(new OperatorToken("+"));
    appendToken(new NumberToken("5"));

    Expression expr = assertDoesNotThrow(() -> parser.parse(stream));

    assertTrue(true);
  }

}
