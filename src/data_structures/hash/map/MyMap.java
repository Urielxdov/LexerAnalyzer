package data_structures.hash.map;

import data_structures.hash.entry.Entry;
import data_structures.set.MyHashSet;

public interface MyMap <K, V>{
    // Implementacion basica de un mapper
    V put(K key, V value);
    V get(K key);
    V remove(K key);
    boolean constainsKey(K key);
    boolean constainsValue(V value);
    boolean isEmpty();
    int size();
    void clear();

    // Metodos para recorrer
    MyHashSet<K> keySet();
    MyHashSet<Entry<K, V>> entrySet();
}
