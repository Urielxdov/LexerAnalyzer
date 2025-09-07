package data_structures.hash.resolver;

import data_structures.hash.functions.DefaultHashFunction;
import data_structures.hash.entry.Entry;
import data_structures.hash.functions.HashFunction;

public class LinearProbingResolver<K, V> implements CollisionResolver<K, V> {
    private HashFunction<K> hashFunction;

    public LinearProbingResolver() {
        this.hashFunction = new DefaultHashFunction<K>();
    }

    @Override
    public void insert(Entry<K, V>[] table, Entry<K, V> entry, int capacity) {
        int index = hashFunction.hash(entry.getKey(), capacity);
        while(true) {
            Entry<K, V> node = table[index];
            if(node == null || node.isDeleted()) {
                table[index] = entry;
                break;
            } else if (node.getKey().equals(entry.getKey())) {
                node.setValue(entry.getValue());
                break;
            }
            index = (index + 1) % capacity;
        }
    }

    @Override
    public Entry<K, V> find(Entry<K, V>[] table, K key, int capacity) {
        int index = hashFunction.hash(key, capacity);
        int start = index;

        while (true) {
            Entry<K, V> node = table[index];
            if(node == null) return null;
            else if (!node.isDeleted() && node.getKey().equals(key)) return node;

            index = (index + 1) % capacity;
            if (index == start) return null;
        }
    }


    @Override
    public void remove(Entry<K, V>[] table, K key, int capacity) {
        Entry<K, V> node = find(table, key, capacity);
        if (node != null) node.deleteNode();
    }
}
