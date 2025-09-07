package data_structures.hash.entry;

public class EntryManager <K, V> implements Entry<K, V> {
    private final K key;
    private V value;
    private boolean deleted;

    public EntryManager(K key, V value) {
        this.key = key;
        this.value = value;
    }


    @Override
    public boolean isDeleted() {
        return deleted;
    }

    @Override
    public V getValue() {
        return value;
    }

    @Override
    public K getKey() {
        return key;
    }

    @Override
    public void setValue(V value) {
        this.value = value;
    }

    @Override
    public void deleteNode() {
        deleted = true;
    }
}
