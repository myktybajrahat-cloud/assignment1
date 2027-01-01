public class IntDeque {
    private int size;
    private int[] array;
    private int front;
    private int rear;

    // No-argument constructor
    public IntDeque() {
        size = 0;
        array = new int[1];
        front = 0;
        rear = 0;
    }

    // Custom constructor
    public IntDeque(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException();
        }

        size = 0;
        array = new int[capacity == 0 ? 1 : capacity];
        front = 0;
        rear = 0;
    }

    // Increases the capacity of the circular array
    private void resize() {
        int[] newArray = new int[array.length * 2];

        for (int i = 0; i < size; i++) {
            newArray[i] = array[(front + i) % array.length];
        }

        array = newArray;
        front = 0;
        rear = size;
    }

    // Adds x at the beginning
    public void addFirst(int x) {
        if (size == array.length) {
            resize();
        }

        front = (front - 1 + array.length) % array.length;
        array[front] = x;
        size++;
    }

    // Returns the first element
    public int peekFirst() {
        if (isEmpty()) {
            throw new java.util.NoSuchElementException();
        }

        return array[front];
    }

    // Removes and returns the first element
    public int removeFirst() {
        if (isEmpty()) {
            throw new java.util.NoSuchElementException();
        }

        int value = array[front];

        front = (front + 1) % array.length;
        size--;

        return value;
    }

    // Adds x at the end
    public void addLast(int x) {
        if (size == array.length) {
            resize();
        }

        array[rear] = x;
        rear = (rear + 1) % array.length;
        size++;
    }

    // Returns the last element
    public int peekLast() {
        if (isEmpty()) {
            throw new java.util.NoSuchElementException();
        }

        int lastIndex = (rear - 1 + array.length) % array.length;

        return array[lastIndex];
    }

    // Removes and returns the last element
    public int removeLast() {
        if (isEmpty()) {
            throw new java.util.NoSuchElementException();
        }

        rear = (rear - 1 + array.length) % array.length;

        int value = array[rear];
        size--;

        return value;
    }

    // Checks whether the deque is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Returns the number of elements
    public int getSize() {
        return size;
    }

    // Returns a copy of the deque as an array
    public int[] toArray() {
        int[] result = new int[size];

        for (int i = 0; i < size; i++) {
            result[i] = array[(front + i) % array.length];
        }

        return result;
    }

    // Returns the logical view of the deque
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("[");

        for (int i = 0; i < size; i++) {
            s.append(array[(front + i) % array.length]);

            if (i < size - 1) {
                s.append(", ");
            }
        }

        s.append("]");

        return s.toString();
    }
}
