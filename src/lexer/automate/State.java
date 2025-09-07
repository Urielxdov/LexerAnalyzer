package lexer.automate;

public interface State {
    StatesConstants binaryProccess(StatesConstants state, char c);
    StatesConstants octalProccess(StatesConstants state, char c);
    StatesConstants hexadecimalProccess(StatesConstants state, char c);
    StatesConstants identifierProccess(StatesConstants state, char c);
}
