package data_structures.lexer;

import data_structures.hash.map.MyHashMap;
import data_structures.hash.map.MyMap;
import data_structures.lexer.errors.LexicalException;
import data_structures.lexer.simbol.Simbol;
import data_structures.lexer.simbol.TokenSimbol;
import data_structures.lexer.token.Token;
import data_structures.list.MyList;

public class Context {
    private MyList<TokenSimbol> tokens;
    private MyList<LexicalException> errors;
    private MyMap<String, Simbol> simbols;
    private MyMap<String, String> reservedWords;
    private MyMap<Character, Integer> simpleCharacters;
    private int numberLine;
    private String currentLine;
    private int initPointer;
    private int endPointer;

    public Context(
            MyList<TokenSimbol> tokens,
            MyList<LexicalException> errors,
            MyMap<String, Simbol> simbols,
            MyMap<String, String> reservedWords,
            MyMap<Character, Integer> simpleCharacters,
            int numberLine,
            String currentLine
    ) {
        this.tokens = tokens;
        this.errors = errors;
        this.simbols = simbols;
        this.reservedWords = reservedWords;
        this.simpleCharacters = simpleCharacters;
        this.numberLine = numberLine;
        this.currentLine = currentLine;
        initPointer = 0;
        endPointer = 0;
    }


    public MyList<TokenSimbol> getTokens() {
        return tokens;
    }

    public MyList<LexicalException> getErrors() {
        return errors;
    }

    public MyMap<String, Simbol> getSimbols() {
        return simbols;
    }

    public MyMap<String, String> getReservedWords() {
        return reservedWords;
    }

    public MyMap<Character, Integer> getSimpleCharacters() {
        return simpleCharacters;
    }

    public String getCurrentLine() {
        return currentLine;
    }

    public int getCurrentNumberLine() {
        return numberLine;
    }

    public void passLine() { numberLine++; }

    public int getInitPointer() { return initPointer; }

    public int getEndPointer() { return endPointer; }

    public void incrementEndPointer() { endPointer++; }

    public void incrementInitPointer() { initPointer++; }

    public void setInitPointer(int initPointer) { this.initPointer = initPointer; }

    public void resetPointers() {
        initPointer = 0;
        endPointer = 0;
    }
}
