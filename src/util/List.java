package util;

import java.util.Iterator;

/**
 * Generic list. add, remove, get by index.
 * @author Dongwook Won
 */
public class List<E> implements Iterable<E> {
    private E[] objects;
    private int size;

    /** Creates empty list. */
    @SuppressWarnings("unchecked")
    public List() {
        objects = (E[]) new Object[4];
        size = 0;
    }

    private int find(E e) {
        for (int i = 0; i < size; i++) {
            if (objects[i] == null && e == null) {
                return i;
            }
            if (objects[i] != null && objects[i].equals(e)) {
                return i;
            }
        }
        return -1;
    }

    private void grow() {
        @SuppressWarnings("unchecked")
        E[] temp = (E[]) new Object[objects.length + 4];
        for (int i = 0; i < size; i++) {
            temp[i] = objects[i];
        }
        objects = temp;
    }

    /** @param e element
     *  @return true if list has e */
    public boolean contains(E e) {
        return find(e) != -1;
    }

    /** @param e element to add */
    public void add(E e) {
        if (size == objects.length) {
            grow();
        }
        objects[size] = e;
        size++;
    }

    /** @param e element to remove */
    public void remove(E e) {
        int idx = find(e);
        if (idx == -1) {
            return;
        }
        objects[idx] = objects[size - 1];
        objects[size - 1] = null;
        size--;
    }

    /** @return true if size is 0 */
    public boolean isEmpty() {
        return size == 0;
    }

    /** @return number of elements */
    public int size() {
        return size;
    }

    /** @return iterator over list */
    @Override
    public Iterator<E> iterator() {
        return new ListIterator();
    }

    /** @param index index
     *  @return element at index */
    public E get(int index) {
        return objects[index];
    }

    /** @param index index
     *  @param e element to set */
    public void set(int index, E e) {
        objects[index] = e;
    }

    /** @param e element
     *  @return index of e or -1 */
    public int indexOf(E e) {
        return find(e);
    }

    private class ListIterator implements Iterator<E> {
        int current = 0;

        @Override
        public boolean hasNext() {
            return !isEmpty() && current < size;
        }

        @Override
        public E next() {
            return objects[current++];
        }
    }
}
