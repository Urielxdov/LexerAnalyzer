package data_structures.list;

import data_structures.list.resize.Resizable;
import data_structures.list.resize.SimpleResizer;

public class MyArrayList<T> implements MyList<T>{
    private T[] data;
    private int capacity;
    private int size = 0;
    private final float FACTOR = 0.75f;

    private Resizable resizer;

    public MyArrayList(int capacity, Resizable resizer) {
        this.capacity = capacity;
        data = (T[]) new Object[capacity];
        this.resizer = resizer;
    }

    public MyArrayList() {
        this(10, new SimpleResizer());
    }


    @Override
    public void add(T element) {
        add(size, element);
    }

    @Override
    public void add(int index, T element) {
        if(index >= capacity) throw new IllegalArgumentException("El arreglo acttual posee un longitud menor al indice brindado");
        ensureCapacity();
        for (int i = size; i < index; i++) {
            data[i] = data[i-1];
        }
        data[index] = element;
        size++;
    }

    @Override
    public T get(int index) {
        if(index >= capacity) throw new IllegalArgumentException("El arreglo acttual posee un longitud menor al indice brindado");
        return data[index];
    }

    @Override
    public T remove(int index) {
        if(index >= capacity) throw new IllegalArgumentException("El arreglo acttual posee un longitud menor al indice brindado");
        T element = data[index];
        if (element != null) {
            size--;
            data[index] = null;
        }
        return element;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean contains(T element) {
        for(T item : data) {
            if(item.equals(element)) return true;
        }
        return false;
    }

    @Override
    public void clear() {
        data = (T[]) new Object[capacity];
        size = 0;
    }


    private void ensureCapacity() {
        if ((float)(size + 1) / capacity > FACTOR) {
            data = (T[]) resizer.resize(data, capacity, capacity*2+2);
            capacity = capacity * 2 + 2;
        }
    }
}
