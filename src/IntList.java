public class IntList {
    int size;
    Node head;

    public IntList() {
        size = 0;
        head = null;
    }

    // Creates a list from the elements of an array
    public IntList(int[] array) {
        this();
        addAll(array);
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void addFirst(int x) {
        head = new Node(x, head);
        size++;
    }

    public void addLast(int x) {
        Node last = new Node(x, null);

        if (head == null) {
            head = last;
        } else {
            Node i = head;

            while (i.next != null) {
                i = i.next;
            }

            i.next = last;
        }

        size++;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("head->");
        Node i = head;

        while (i != null) {
            s.append(i.x);
            s.append("->");
            i = i.next;
        }

        s.append("null");
        return s.toString();
    }

    // Inserts x at index i
    public void add(int i, int x) {
        if (i < 0 || i > size) {
            throw new IndexOutOfBoundsException();
        }

        if (i == 0) {
            addFirst(x);
            return;
        }

        Node current = head;

        for (int j = 0; j < i - 1; j++) {
            current = current.next;
        }

        current.next = new Node(x, current.next);
        size++;
    }

    // Removes and returns the first element
    public int removeFirst() {
        if (isEmpty()) {
            throw new java.util.NoSuchElementException();
        }

        int value = head.x;
        head = head.next;
        size--;

        return value;
    }

    // Removes and returns the last element
    public int removeLast() {
        if (isEmpty()) {
            throw new java.util.NoSuchElementException();
        }

        if (size == 1) {
            return removeFirst();
        }

        Node current = head;

        while (current.next.next != null) {
            current = current.next;
        }

        int value = current.next.x;
        current.next = null;
        size--;

        return value;
    }

    // Removes and returns the element at index i
    public int remove(int i) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException();
        }

        if (i == 0) {
            return removeFirst();
        }

        Node current = head;

        for (int j = 0; j < i - 1; j++) {
            current = current.next;
        }

        int value = current.next.x;

        current.next = current.next.next;
        size--;

        return value;
    }

    // Returns the element at index i
    public int get(int i) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException();
        }

        Node current = head;

        for (int j = 0; j < i; j++) {
            current = current.next;
        }

        return current.x;
    }

    // Replaces the element and returns its old value
    public int set(int i, int x) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException();
        }

        Node current = head;

        for (int j = 0; j < i; j++) {
            current = current.next;
        }

        int oldValue = current.x;
        current.x = x;

        return oldValue;
    }

    // Reverses the list in-place
    public void reverse() {
        Node prev = null;
        Node current = head;

        while (current != null) {
            Node next = current.next;

            current.next = prev;
            prev = current;
            current = next;
        }

        head = prev;
    }

    // Removes all elements that are equal to x
    public void removeElements(int x) {
        while (head != null && head.x == x) {
            head = head.next;
            size--;
        }

        Node current = head;

        while (current != null && current.next != null) {
            if (current.next.x == x) {
                current.next = current.next.next;
                size--;
            } else {
                current = current.next;
            }
        }
    }

    // Appends all elements from the array in the same order
    public void addAll(int[] array) {
        if (array.length == 0) {
            return;
        }

        Node last = head;

        if (last != null) {
            while (last.next != null) {
                last = last.next;
            }
        }

        for (int i = 0; i < array.length; i++) {
            Node newNode = new Node(array[i], null);

            if (last == null) {
                head = newNode;
            } else {
                last.next = newNode;
            }

            last = newNode;
            size++;
        }
    }

    // Converts the list to an array of values
    public int[] toArray() {
        int[] array = new int[size];

        Node current = head;
        int i = 0;

        while (current != null) {
            array[i] = current.x;
            current = current.next;
            i++;
        }

        return array;
    }

    class Node {
        int x;
        Node next;

        Node(int x, Node next) {
            this.x = x;
            this.next = next;
        }
    }

    static void main() {
        IntList list = new IntList();

        System.out.println(list);

        list.addFirst(5);
        list.addLast(7);
        list.addLast(3);

        System.out.println(list);
    }
}
