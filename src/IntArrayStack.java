public class IntArrayStack implements IntStack {
    private IntArray stack;

    public IntArrayStack() {
        stack = new IntArray();
    }

    @Override
    public void push(int x) {
        stack.addLast(x);
    }

    @Override
    public int pop() {
        if (empty()) {
            throw new java.util.NoSuchElementException();
        }

        return stack.removeLast();
    }

    @Override
    public int peek() {
        if (empty()) {
            throw new java.util.NoSuchElementException();
        }

        return stack.get(stack.getSize() - 1);
    }

    @Override
    public boolean empty() {
        return stack.isEmpty();
    }

    @Override
    public String toString() {
        return stack.toString();
    }

    static void main() {
        IntArrayStack s = new IntArrayStack();
        System.out.println(s);
    }
}
