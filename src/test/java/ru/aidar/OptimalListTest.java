package ru.aidar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OptimalListTest {

    private OptimalList<Integer> list;

    @BeforeEach
    void setUp() {
        list = new OptimalList<>();
    }

    @Test
    void testInitialListIsEmpty() {
        assertEquals(0, list.size());
    }

    @Test
    void testAddAndGetElements() {
        list.addLast(10);
        assertEquals(1, list.size());
        assertEquals(10, list.get(0));

        list.addLast(20);
        assertEquals(2, list.size());
        assertEquals(20, list.get(1));
    }

    @Test
    void testTransitionToArrayAndArrayList() {
        for (int i = 1; i <= 5; i++) {
            list.addLast(i);
        }
        assertEquals(5, list.size());
        assertEquals(5, list.get(4));

        list.addLast(6);
        assertEquals(6, list.size());
        assertEquals(6, list.get(5));
    }

    @Test
    void testRemoveLast() {
        list.addLast(1);
        list.addLast(2);
        list.removeLast();
        assertEquals(1, list.size());
        assertEquals(1, list.get(0));

        list.removeLast();
        assertEquals(0, list.size());
    }

    @Test
    void testTransitionFromArrayListToArrayOnRemove() {
        for (int i = 1; i <= 6; i++) {
            list.addLast(i);
        }
        assertEquals(6, list.size());

        list.removeLast();
        assertEquals(5, list.size());
        assertEquals(5, list.get(4));
    }

    @Test
    void testSetElement() {
        list.addLast(10);
        list.set(0, 100);
        assertEquals(100, list.get(0));

        list.addLast(20);
        list.addLast(30);
        list.set(2, 300);
        assertEquals(300, list.get(2));
    }

    @Test
    void testToStringMethod() {
        assertEquals("[]", list.toString());
        list.addLast(1);
        assertEquals("[1]", list.toString());
        list.addLast(2);
        list.addLast(3);
        assertEquals("[1, 2, 3]", list.toString());
    }

    @Test
    void testGetThrowsIndexOutOfBounds() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
        list.addLast(1);
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
    }

    @Test
    void testSetThrowsIndexOutOfBounds() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.set(0, 1));
    }

    @Test
    void testRemoveLastThrowsIllegalState() {
        assertThrows(IllegalStateException.class, () -> list.removeLast());
    }
}