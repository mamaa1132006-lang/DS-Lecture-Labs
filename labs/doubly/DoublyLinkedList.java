package labs.doubly;

public class DoublyLinkedList {
    private static class Node {
        int value;
        Node previous;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    private Node first;
    private Node last;
    private int size;

    public void addFirst(int value) {
        Node node = new Node(value);
        if (first == null) {
            first = last = node;
        } else {
            node.next = first;
            first.previous = node;
            first = node;
        }
        size++;
    }

    public void addLast(int value) {
        Node node = new Node(value);
        if (last == null) {
            first = last = node;
        } else {
            node.previous = last;
            last.next = node;
            last = node;
        }
        size++;
    }

    public int removeLast() {
        if (last == null) {
            throw new IllegalStateException("list is empty");
        }
        int value = last.value;
        if (first == last) {
            first = last = null;
        } else {
            last = last.previous;
            last.next = null;
        }
        size--;
        return value;
    }

    public int size() {
        return size;
    }

    public void printForward() {
        Node current = first;
        while (current != null) {
            System.out.print(current.value);
            if (current.next != null) {
                System.out.print(" <-> ");
            }
            current = current.next;
        }
        System.out.println();
    }

    public void printBackward() {
        Node current = last;
        while (current != null) {
            System.out.print(current.value);
            if (current.previous != null) {
                System.out.print(" <-> ");
            }
            current = current.previous;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(20);
        list.addLast(30);
        list.addFirst(10);
        list.printForward();
        list.printBackward();
        System.out.println("removed last: " + list.removeLast());
        list.printForward();
        System.out.println("size: " + list.size());
    }
}
