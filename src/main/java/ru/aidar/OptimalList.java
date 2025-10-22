package ru.aidar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class OptimalList<E> {

    private int size;
    private Object data;

    public void addLast(E element) {
        if (size == 0) {
            data = element;
        } else if (size == 1) {
            Object[] array = new Object[5];
            array[0] = data;
            array[1] = element;
            data = array;
        } else if (size < 5) {
            ((Object[]) data)[size] = element;
        } else if (size == 5) {
            List<Object> list = new ArrayList<>(6);
            list.addAll(Arrays.asList((Object[]) data));
            list.add(element);
            data = list;
        } else {
            List<E> list = (List<E>) data;
            list.add(element);
        }
        size++;
    }

    public void removeLast() {
        if (size == 0) {
            throw new IllegalStateException("Список пуст");
        }

        size--;

        if (size == 0) {
            data = null;
        } else if (size == 1) {
            data = ((Object[]) data)[0];
        } else if (size < 5) {
            ((Object[]) data)[size] = null;
        } else if (size == 5) {
            List<E> list = (List<E>) data;
            Object[] array = new Object[5];
            for (int i = 0; i < 5; i++) {
                array[i] = list.get(i);
            }
            data = array;
        } else {
            List<E> list = (List<E>) data;
            list.remove(size);
        }
    }

    public E get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс: " + index + ", Размер: " + size);
        }

        if (size == 1) {
            return (E) data;
        } else if (size <= 5) {
            return (E) ((Object[]) data)[index];
        } else {
            return ((List<E>) data).get(index);
        }
    }

    public void set(int index, E element) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс: " + index + ", Размер: " + size);
        }

        if (size == 1) {
            data = element;
        } else if (size <= 5) {
            ((Object[]) data)[index] = element;
        } else {
            ((List<E>) data).set(index, element);
        }
    }

    public int size() {
        return size;
    }

    @Override
    public String toString() {
        if (size == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(get(i));
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}