package data_structures.hash.entry;

public interface Entry<K, V> {
    boolean isDeleted();
    V getValue();
    K getKey();
    void setValue(V value);
    void deleteNode();
}
