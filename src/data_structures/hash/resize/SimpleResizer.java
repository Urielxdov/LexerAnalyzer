package data_structures.hash.resize;

import data_structures.hash.entry.Entry;
import data_structures.hash.functions.HashFunction;

public class SimpleResizer <K, V> implements Resizable<K, V> {
    @Override
    public Entry<K, V>[] resize(Entry<K, V>[] data, int oldCapacity, int newCapacity, HashFunction<K> hashFunction) {
        Entry<K, V>[] newData = new Entry[newCapacity];
        for (Entry<K, V> node : data) {
            if(node != null && !node.isDeleted()) {
                int index = hashFunction.hash(node.getKey(), newCapacity);
                while (newData[index] != null) index = (index + 1) % newCapacity;
                newData[index] = node;
            }
        }
        return newData;
    }
}
