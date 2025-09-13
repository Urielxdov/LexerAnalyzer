package data_structures.lexer.errors;

public class LexicalException extends Exception{
    private int line;
    private String lexeme;

    public LexicalException(String message, String lexeme, int line) {
        super(message);
        this.line = line;
        this.lexeme = lexeme;
    }

    public int getLine() {
        return line;
    }

    public String getLexeme() {
        return lexeme;
    }
}
