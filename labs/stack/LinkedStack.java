package labs.stack;

public class LinkedStack implements IntStack {
    private static class Node {
        int value;
        Node below;

        Node(int value, Node below) {
            this.value = value;
            this.below = below;
        }
    }

    private Node top;
    private int size;

    @Override
    public void push(int value) {
        top = new Node(value, top);
        size++;
    }

    @Override
    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("stack is empty");
        }
        int value = top.value;
        top = top.below;
        size--;
        return value;
    }

    @Override
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("stack is empty");
        }
        return top.value;
    }

    @Override
    public boolean isEmpty() {
        return top == null;
    }

    @Override
    public int size() {
        return size;
    }
}
