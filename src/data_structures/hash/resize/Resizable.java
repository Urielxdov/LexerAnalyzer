package data_structures.hash.resize;

import data_structures.hash.entry.Entry;
import data_structures.hash.functions.HashFunction;

public interface Resizable<K, V> {
    Entry<K, V>[] resize(Entry<K, V>[] data, int oldCapacity, int newCapacity, HashFunction<K> hashFunction);
}
