package data_structures.lexer.handlers;

import data_structures.lexer.Context;

interface TokenHandler {
    boolean accept(char c);
    boolean processChar(String string, int init, Context ctx);
}

