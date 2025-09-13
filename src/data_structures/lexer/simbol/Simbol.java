package data_structures.lexer.simbol;

import data_structures.lexer.token.Token;

public interface Simbol {
    Token getType();
    int getId();
}
