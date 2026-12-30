package labs.circular;

public class CircularLinkedList {
    private static class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    private Node last;
    private int size;

    public void addLast(int value) {
        Node node = new Node(value);
        if (last == null) {
            node.next = node;
            last = node;
        } else {
            node.next = last.next;
            last.next = node;
            last = node;
        }
        size++;
    }

    public void addFirst(int value) {
        Node node = new Node(value);
        if (last == null) {
            node.next = node;
            last = node;
        } else {
            node.next = last.next;
            last.next = node;
        }
        size++;
    }

    public int removeFirst() {
        if (last == null) {
            throw new IllegalStateException("list is empty");
        }
        Node first = last.next;
        int value = first.value;
        if (first == last) {
            last = null;
        } else {
            last.next = first.next;
        }
        size--;
        return value;
    }

    public int size() {
        return size;
    }

    public void print() {
        if (last == null) {
            System.out.println("[]");
            return;
        }
        Node current = last.next;
        for (int i = 0; i < size; i++) {
            System.out.print(current.value + " -> ");
            current = current.next;
        }
        System.out.println("back to " + last.next.value);
    }

    public static void main(String[] args) {
        CircularLinkedList list = new CircularLinkedList();
        list.addLast(20);
        list.addLast(30);
        list.addFirst(10);
        list.print();
        System.out.println("removed first: " + list.removeFirst());
        list.print();
        System.out.println("size: " + list.size());
    }
}
