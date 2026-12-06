package ru.mirea.block5.lab23.task02;

public class LinkedQueue extends AbstractQueue {
    private static class Node {
        Object value; Node next;
        Node(Object value) { this.value = value; }
    }
    private Node head, tail;
    protected void insert(Object value) {
        Node node = new Node(value);
        if (tail == null) head = node;
        else tail.next = node;
        tail = node;
    }
    protected Object first() { return head.value; }
    protected void remove() { head = head.next; if (head == null) tail = null; }
}
