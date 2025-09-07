package data_structures.hash.map;

import data_structures.hash.functions.DefaultHashFunction;
import data_structures.hash.entry.Entry;
import data_structures.hash.entry.EntryManager;
import data_structures.hash.functions.HashFunction;
import data_structures.hash.resize.Resizable;
import data_structures.hash.resize.SimpleResizer;
import data_structures.hash.resolver.CollisionResolver;
import data_structures.hash.resolver.LinearProbingResolver;
import data_structures.set.MyHashSet;

public class MyHashMap <K, V> implements MyMap<K, V> {
    private int capacity;
    private int size;
    private Entry<K, V>[] data;
    private float FACTOR = 0.75f;
    // Inyeccion de dependencias
    private HashFunction<K> hashFunction;
    private CollisionResolver<K, V> resolver;
    private Resizable<K, V> resizable;


    public MyHashMap(int capacity, HashFunction<K> hashFunction, CollisionResolver<K, V> resolver, Resizable<K, V> resizable) {
        this.hashFunction = hashFunction;
        this.resolver = resolver;
        this.data = (Entry<K, V>[]) new Entry[capacity];
        this.capacity = capacity;
        this.resizable = resizable;
    }

    public MyHashMap(int capacity) {
        this(capacity, new DefaultHashFunction<K>(), new LinearProbingResolver<K, V>(), new SimpleResizer<>());
    }

    public  MyHashMap() {
        this(10);
    }


    @Override
    public V put(K key, V value) {
        if ( key == null) throw new IllegalArgumentException("La llave no puede estar vacia");
        ensureCapacity();

        Entry<K, V> newValue = new EntryManager<>(key, value);
        resolver.insert(data, newValue, capacity);
        size++;
        return value;
    }

    @Override
    public V get(K key) {
        Entry<K, V> node = resolver.find(data, key, capacity);
        if(node == null) throw new RuntimeException("La llavce no existe en este hashmap");
        return node.getValue();
    }

    @Override
    public V remove(K key) {
        Entry<K, V> node = resolver.find(data, key, capacity);
        if(node != null) {
            resolver.remove(data, key, capacity);
            size--;
            return node.getValue();
        }
        throw new RuntimeException("La llave no existe en este hashmap");
    }

    @Override
    public boolean constainsKey(K key) {
        Entry<K, V> node = resolver.find(data, key, capacity);
        return node != null;
    }

    @Override
    public boolean constainsValue(V value) {
        for(Entry<K, V> node : data) {
            if (node != null && !node.isDeleted() && node.getValue().equals(value)) return true;
        }
        return false;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {
        data = (Entry<K, V>[]) new Entry[capacity];
        size = 0;
    }

    @Override
    public MyHashSet<K> keySet() {
        return null;
    }

    @Override
    public MyHashSet<Entry<K, V>> entrySet() {
        return null;
    }


    private void ensureCapacity() {
        if ((float)(size + 1) / capacity > FACTOR) {
            data = resizable.resize(data, capacity, capacity * 2, hashFunction);
            capacity *= 2;
        }
    }


}
