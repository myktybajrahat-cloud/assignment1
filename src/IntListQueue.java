public class IntListQueue implements IntQueue {
    private IntList queue;
    private IntList.Node tail;

    IntListQueue() {
        queue = new IntList();
        tail = null;
    }

    @Override
    public void enqueue(int x) {
        if (queue.isEmpty()) {
            queue.addFirst(x);
            tail = queue.head;
        } else {
            IntList.Node newNode = queue.new Node(x, null);

            tail.next = newNode;
            tail = newNode;
            queue.size++;
        }
    }

    @Override
    public int dequeue() {
        if (empty()) {
            throw new java.util.NoSuchElementException();
        }

        int value = queue.removeFirst();

        if (queue.isEmpty()) {
            tail = null;
        }

        return value;
    }

    @Override
    public int peek() {
        if (empty()) {
            throw new java.util.NoSuchElementException();
        }

        return queue.get(0);
    }

    @Override
    public boolean empty() {
        return queue.isEmpty();
    }

    @Override
    public String toString() {
        return queue.toString();
    }

    static void main() {
        IntListQueue q = new IntListQueue();
        System.out.println(q);
    }
}
