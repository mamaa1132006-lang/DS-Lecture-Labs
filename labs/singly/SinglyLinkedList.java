package labs.singly;

public class SinglyLinkedList {
    private static class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    private Node first;
    private int size;

    public void addFirst(int value) {
        Node node = new Node(value);
        node.next = first;
        first = node;
        size++;
    }

    public void addLast(int value) {
        Node node = new Node(value);
        if (first == null) {
            first = node;
        } else {
            Node current = first;
            while (current.next != null) {
                current = current.next;
            }
            current.next = node;
        }
        size++;
    }

    public int removeFirst() {
        if (first == null) {
            throw new IllegalStateException("list is empty");
        }
        int value = first.value;
        first = first.next;
        size--;
        return value;
    }

    public boolean contains(int value) {
        Node current = first;
        while (current != null) {
            if (current.value == value) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public int size() {
        return size;
    }

    public void print() {
        Node current = first;
        while (current != null) {
            System.out.print(current.value);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addLast(20);
        list.addLast(30);
        list.addFirst(10);
        list.print();
        System.out.println("contains 20: " + list.contains(20));
        System.out.println("removed first: " + list.removeFirst());
        list.print();
        System.out.println("size: " + list.size());
    }
}
