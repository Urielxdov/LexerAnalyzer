package data_structures.hash.resolver;

import data_structures.hash.entry.Entry;

public interface CollisionResolver<K, V> {
    void insert(Entry<K, V>[] table, Entry<K, V> entry, int capacity);
    Entry<K, V> find(Entry<K, V>[] table, K key, int capacity);
    void remove(Entry<K, V>[] table, K key, int capacity);
}
