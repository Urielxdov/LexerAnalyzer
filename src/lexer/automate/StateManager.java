package lexer.automate;

public class StateManager implements State {

    @Override
    public StatesConstants binaryProccess(StatesConstants state, char c) {
        // '0', '1' o 'B' → binario
        if (c == '0' || c == '1' || c == 'B') {
            return StatesConstants.BINARY;
        }
        return StatesConstants.OCTAL;
    }

    @Override
    public StatesConstants octalProccess(StatesConstants state, char c) {
        // '0' a '7' o 'O' → octal
        if ((c >= '0' && c <= '7') || c == 'O') {
            return StatesConstants.OCTAL;
        }
        return StatesConstants.HEXADECIMAL;
    }

    @Override
    public StatesConstants hexadecimalProccess(StatesConstants state, char c) {
        // '0' a '9', 'A' a 'F', 'a' a 'f' → hexadecimal
        if ((c >= '0' && c <= '9') ||
                (c >= 'A' && c <= 'F') ||
                (c >= 'a' && c <= 'f')) {
            return StatesConstants.HEXADECIMAL;
        }
        return StatesConstants.IDENTIFIER;
    }

    @Override
    public StatesConstants identifierProccess(StatesConstants state, char c) {
        // 'a' a 'z' → identificador
        if (c >= 'a' && c <= 'z') {
            return StatesConstants.IDENTIFIER;
        }
        return StatesConstants.UNKNOWN;
    }
}
