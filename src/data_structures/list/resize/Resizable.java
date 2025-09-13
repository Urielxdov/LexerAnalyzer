package data_structures.list.resize;

public interface Resizable <E>{
    E[] resize (E[] data, int oldCapacity, int newCapacity);
}
