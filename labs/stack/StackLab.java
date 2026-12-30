package labs.stack;

public class StackLab {
    private static void demo(String name, IntStack stack) {
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println(name + " peek: " + stack.peek());
        System.out.print(name + " pop order: ");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        demo("ArrayStack", new ArrayStack());
        demo("LinkedStack", new LinkedStack());
    }
}
