package data_structures.lexer.simbol;

import data_structures.lexer.token.Token;

public class TokenSimbol implements Simbol{
    private final Token type;
    private final int id;

    public TokenSimbol(Token type, int id) {
        this.type = type;
        this.id = id;
    }

    @Override
    public Token getType() {
        return type;
    }

    @Override
    public int getId() {
        return id;
    }
}
