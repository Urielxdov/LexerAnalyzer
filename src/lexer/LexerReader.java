package lexer;

public interface LexerReader {
    char nextCharacter();
    void markStart();
    void markEnd();
    String getLexema();
    boolean hasNext();
}
