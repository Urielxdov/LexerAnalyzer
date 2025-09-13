package data_structures.list.resize;

public class SimpleResizer <E> implements Resizable<E> {
    @Override
    public E[] resize(E[] data, int oldCapacity, int newCapacity) {
        E[] newData = (E[]) new Object[newCapacity];
        for(int i = 0; i < oldCapacity; i++) newData[i] = data[i];
        return newData;
    }
}
