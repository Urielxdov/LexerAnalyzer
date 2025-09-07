package data_structures.set;

public interface MySet <E>{
    boolean add(E element);
    boolean remove(E element);
    boolean constains(E element);
    int size();
    boolean isEmpty();
    void clear();
}

