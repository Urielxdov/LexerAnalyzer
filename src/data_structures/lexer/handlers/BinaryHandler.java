package data_structures.lexer.handlers;

import data_structures.lexer.Context;
import data_structures.lexer.errors.LexicalException;
import data_structures.lexer.simbol.TokenSimbol;
import data_structures.lexer.token.Token;
import data_structures.lexer.validators.Validator;

public class BinaryHandler implements TokenHandler{
    private char END_BINARY = 'B';
    private int ID = 200;
    private Validator validator;

    public BinaryHandler(Validator validator) {
        this.validator = validator;
    }
    @Override
    public boolean accept(char c) {
        return c == '0' || c == '1';
    }

    @Override
    public boolean processChar(String string, int init, Context ctx) {
        int fin = init;
        boolean error = false;

        while(fin < string.length()) {
            if(accept(string.charAt(fin))) fin++;
            else if(string.charAt(fin) == END_BINARY) {

                if(string.length() == fin+1 && validator.endLexeme(string.charAt(fin+1))) {
                    String lexeme = new String(string.toCharArray(), init, fin - init + 1);
                    if(error) {
                        ctx.getErrors().add(new LexicalException("Binario mal escrito", lexeme, ctx.getCurrentNumberLine()));
                        error = false;
                    } else {
                        ctx.getTokens().add(new TokenSimbol(Token.BINARY, ID));
                        return true;
                    }
                } else {
                    error = true;
                }
            } else {
                return false;
            }
        }
        return false;
    }
}
