package data_structures.lexer.validators;

public class EndLexemesFunction implements Validator{
    @Override
    public boolean endLexeme(char c) {
        return (c == ' ') || (c == '\n') || (c == '\t');
    }
}

