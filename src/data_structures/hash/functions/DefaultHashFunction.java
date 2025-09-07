package data_structures.hash.functions;

public class DefaultHashFunction<K> implements HashFunction<K> {

    @Override
    public int hash(K key, int capacity) {
        return Math.abs(key.hashCode()) % capacity;
    }
}
