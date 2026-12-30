package labs.stack;

public interface IntStack {
    void push(int value);

    int pop();

    int peek();

    boolean isEmpty();

    int size();
}
