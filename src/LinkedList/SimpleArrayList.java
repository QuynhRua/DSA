package LinkedList;

import java.util.Iterator;

public class SimpleArrayList<T> implements ListInterface<T>{
    private T[] array;
    private int n = 0;
    private int defaultSize = 100;
    public SimpleArrayList() {
        array = (T[]) new Object[defaultSize];
    }
    public SimpleArrayList(int capacity) {
    // Hàm dựng với kích thước mảng là capacity
        array = (T[]) new Object[capacity];
    }
    public void add(T data) {
        // Neu mang het cho trong
        if (n == array.length) {
            T[] arrayCopy = (T[]) new Object[array.length * 2];
            for (int i = 0; i < n; i++) {
                arrayCopy[i] = array[i];
            }
            array = arrayCopy;
        }
        array[n] = data;
        n++;
    }
    public T get(int i) {
        if (i < 0 || i >= n) {
            return null;
        }
        return array[i];
    }
    public void set(int i, T data) {
        if (i < 0 || i >= n) {
            return;
        }
        array[i] = data;
    }
    public void remove(T data) {
        int index = 0;
        for (int i = 0; i < n; i++) {
            if (!array[i].equals(data)) {
                array[index++] = array[i];
            }
        }
        n = index;
    }
    public void isContain(T data) {
        if (n == 0) {
            System.out.println("Mang ko chua data");
            return;
        }
        for (int i = 0; i < n; i++) {
            if (array[i].equals(data)) {
                System.out.println("Mang chua data");
                return;
            }
        }
        System.out.println("Mang ko chua data");
    }
    public int size() {
        return n;
    }
    public boolean isEmpty() {
        return n == 0;
    }
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < n;
            }

            @Override
            public T next() {
                return array[index++];
            }
        };
    }
}

