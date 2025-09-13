package data_structures.list;

public class MyLinkedList <T> implements MyList{
    private T[] data;
    private int capacity;
    private int size;

    public MyLinkedList(int capacity) {
        this.capacity = capacity;
        data = (T[]) new Object[capacity];
    }

    public MyLinkedList() {
        this(10);
    }

    @Override
    public void add(Object element) {

    }

    @Override
    public void add(int index, Object element) {

    }

    @Override
    public Object get(int index) {
        return null;
    }

    @Override
    public T remove(int index) {
        return null;
    }

    @Override
    public int size() {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public boolean contains(Object element) {
        return false;
    }

    @Override
    public void clear() {

    }
}
