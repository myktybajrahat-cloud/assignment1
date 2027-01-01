public class IntArray {
    private int size;
    private int[] data;

    // no-argument constructor
    public IntArray() {
        size = 0;
        data = new int[1];
    }

    // custom constructor from int[] array
    public IntArray(int[] array) {
        size = array.length;
        data = new int[Math.max(1, size)];

        for (int i = 0; i < size; i++) {
            data[i] = array[i];
        }
    }

    // copy constructor
    public IntArray(IntArray array) {
        size = array.size;
        data = new int[array.data.length];

        for (int i = 0; i < size; i++) {
            data[i] = array.data[i];
        }
    }

    // checks if the array is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // getter for size
    public int getSize() {
        return size;
    }

    // getter for capacity
    public int getCapacity() {
        return data.length;
    }

    // adds x at the end
    public void addLast(int x) {
        if (size == data.length) {
            int[] buffer = new int[data.length * 2];

            for (int i = 0; i < size; i++) {
                buffer[i] = data[i];
            }

            data = buffer;
        }

        data[size] = x;
        size++;
    }

    // adds x at the beginning
    public void addFirst(int x) {
        if (size == data.length) {
            int[] buffer = new int[data.length * 2];

            for (int i = 0; i < size; i++) {
                buffer[i] = data[i];
            }

            data = buffer;
        }

        for (int i = size; i > 0; i--) {
            data[i] = data[i - 1];
        }

        data[0] = x;
        size++;
    }

    // adds x at position i
    public void add(int i, int x) {
        if (i < 0 || i > size) {
            throw new IndexOutOfBoundsException();
        }

        if (size == data.length) {
            int[] buffer = new int[data.length * 2];

            for (int j = 0; j < size; j++) {
                buffer[j] = data[j];
            }

            data = buffer;
        }

        for (int j = size; j > i; j--) {
            data[j] = data[j - 1];
        }

        data[i] = x;
        size++;
    }

    // returns the element at position i
    public int get(int i) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException();
        }

        return data[i];
    }

    // sets the element at position i to x
    public void set(int i, int x) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException();
        }

        data[i] = x;
    }

    // removes and returns the first element
    public int removeFirst() {
        return remove(0);
    }

    // removes and returns the last element
    public int removeLast() {
        return remove(size - 1);
    }

    // removes and returns the element at position i
    public int remove(int i) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException();
        }

        int removed = data[i];

        for (int j = i; j < size - 1; j++) {
            data[j] = data[j + 1];
        }

        size--;

        return removed;
    }

    // returns the first occurrence of x
    public int indexOf(int x) {
        for (int i = 0; i < size; i++) {
            if (data[i] == x) {
                return i;
            }
        }

        return -1;
    }

    // returns an independent copy
    @Override
    public IntArray clone() {
        return new IntArray(this);
    }

    // reverses the array in-place
    public void reverse() {
        for (int i = 0; i < size / 2; i++) {
            int temp = data[i];
            data[i] = data[size - 1 - i];
            data[size - 1 - i] = temp;
        }
    }

    // removes duplicates in-place
    public void removeDuplicates() {
        int newSize = 0;

        for (int i = 0; i < size; i++) {
            boolean duplicate = false;

            for (int j = 0; j < newSize; j++) {
                if (data[i] == data[j]) {
                    duplicate = true;
                    break;
                }
            }

            if (!duplicate) {
                data[newSize] = data[i];
                newSize++;
            }
        }

        size = newSize;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("[");

        for (int i = 0; i < size - 1; i++) {
            s.append(data[i] + ", ");
        }

        if (size > 0) {
            s.append(data[size - 1]);
        }

        s.append("]");
        return s.toString();
    }

    // testing your class
    static void main() {
        IntArray A = new IntArray();

        System.out.println(A.isEmpty());
        System.out.println(A);

        A.addLast(7);
        A.addLast(8);
        A.addLast(6);

        System.out.println(A);
        System.out.println(A.getSize());
        System.out.println(A.getCapacity());
        System.out.println(A.isEmpty());
    }
}
