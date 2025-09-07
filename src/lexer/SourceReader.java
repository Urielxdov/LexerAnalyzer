package lexer;

public class SourceReader implements LexerReader {
    @Override
    public char nextCharacter() {
        return 0;
    }

    @Override
    public void markStart() {

    }

    @Override
    public void markEnd() {

    }

    @Override
    public String getLexema() {
        return "";
    }

    @Override
    public boolean hasNext() {
        return false;
    }
}
