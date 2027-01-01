public class IntStackQueue implements IntQueue {
    private IntStack s1, s2;

    public IntStackQueue() {
        s1 = new IntArrayStack();
        s2 = new IntArrayStack();
    }

    private void moveElements() {
        if (s2.empty()) {
            while (!s1.empty()) {
                s2.push(s1.pop());
            }
        }
    }

    @Override
    public void enqueue(int x) {
        s1.push(x);
    }

    @Override
    public int dequeue() {
        if (empty()) {
            throw new java.util.NoSuchElementException();
        }

        moveElements();

        return s2.pop();
    }

    @Override
    public int peek() {
        if (empty()) {
            throw new java.util.NoSuchElementException();
        }

        moveElements();

        return s2.peek();
    }

    @Override
    public boolean empty() {
        return s1.empty() && s2.empty();
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        int count = 0;

        // Read and temporarily move output elements
        while (!s2.empty()) {
            int value = s2.pop();

            if (result.length() > 1) {
                result.append(", ");
            }

            result.append(value);
            s1.push(value);
            count++;
        }

        // Restore the output stack
        for (int i = 0; i < count; i++) {
            s2.push(s1.pop());
        }

        // Move input elements to the output stack
        count = 0;

        while (!s1.empty()) {
            s2.push(s1.pop());
            count++;
        }

        // Read and restore the input stack
        for (int i = 0; i < count; i++) {
            int value = s2.pop();

            if (result.length() > 1) {
                result.append(", ");
            }

            result.append(value);
            s1.push(value);
        }

        result.append("]");

        return result.toString();
    }

    static void main() {
        IntQueue q = new IntStackQueue();
        System.out.println(q);
    }
}
