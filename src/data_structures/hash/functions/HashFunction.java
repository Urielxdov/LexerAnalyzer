package data_structures.hash.functions;

public interface HashFunction <K>{
    int hash(K key, int capacity);
}
