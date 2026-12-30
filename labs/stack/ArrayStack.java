package labs.stack;

import java.util.Arrays;

public class ArrayStack implements IntStack {
    private int[] values = new int[4];
    private int top = 0;

    @Override
    public void push(int value) {
        if (top == values.length) {
            values = Arrays.copyOf(values, values.length * 2);
        }
        values[top++] = value;
    }

    @Override
    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("stack is empty");
        }
        return values[--top];
    }

    @Override
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("stack is empty");
        }
        return values[top - 1];
    }

    @Override
    public boolean isEmpty() {
        return top == 0;
    }

    @Override
    public int size() {
        return top;
    }
}
