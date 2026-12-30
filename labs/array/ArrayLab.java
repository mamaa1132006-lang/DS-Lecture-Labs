package labs.array;

import java.util.Arrays;

public class ArrayLab {
    private int[] values;
    private int count;

    public ArrayLab(int capacity) {
        values = new int[capacity];
        count = 0;
    }

    public void add(int value) {
        if (count == values.length) {
            values = Arrays.copyOf(values, values.length * 2);
        }
        values[count++] = value;
    }

    public void insertAt(int index, int value) {
        if (index < 0 || index > count) {
            throw new IndexOutOfBoundsException("index: " + index);
        }
        if (count == values.length) {
            values = Arrays.copyOf(values, values.length * 2);
        }
        for (int i = count; i > index; i--) {
            values[i] = values[i - 1];
        }
        values[index] = value;
        count++;
    }

    public int removeAt(int index) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("index: " + index);
        }
        int removed = values[index];
        for (int i = index; i < count - 1; i++) {
            values[i] = values[i + 1];
        }
        count--;
        return removed;
    }

    public int indexOf(int value) {
        for (int i = 0; i < count; i++) {
            if (values[i] == value) {
                return i;
            }
        }
        return -1;
    }

    public int size() {
        return count;
    }

    public void print() {
        System.out.print("[");
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(values[i]);
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        ArrayLab lab = new ArrayLab(3);
        lab.add(10);
        lab.add(20);
        lab.add(40);
        lab.insertAt(2, 30);
        lab.print();
        System.out.println("index of 30: " + lab.indexOf(30));
        System.out.println("removed: " + lab.removeAt(0));
        lab.print();
        System.out.println("size: " + lab.size());
    }
}
