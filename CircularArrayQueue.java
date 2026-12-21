import java.util.NoSuchElementException;

@SuppressWarnings("unchecked")
public class CircularArrayQueue<T> implements SimpleQueue<T> {
    private static final int INITIAL_CAPACITY = 4;

    private Object[] elements;
    private int head;
    private int tail;
    private int size;

    public CircularArrayQueue() {
        this.elements = new Object[INITIAL_CAPACITY];
        this.head = 0;
        this.tail = 0;
        this.size = 0;
    }

    @Override
    public void enqueue(T item) {
        if (size == elements.length) {
            growCapacity();
        }
        elements[tail] = item;
        tail = (tail + 1) % elements.length;
        size++;
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty.");
        }
        T removedItem = (T) elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return removedItem;
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty.");
        }
        return (T) elements[head];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    public int capacity() {
        return elements.length;
    }

    private void growCapacity() {
        Object[] newElements = new Object[elements.length * 2];
        for (int index = 0; index < size; index++) {
            int sourceIndex = (head + index) % elements.length;
            newElements[index] = elements[sourceIndex];
        }
        elements = newElements;
        head = 0;
        tail = size;
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder builder = new StringBuilder("[");
        for (int index = 0; index < size; index++) {
            int currentIndex = (head + index) % elements.length;
            builder.append(elements[currentIndex]);
            if (index < size - 1) {
                builder.append(", ");
            }
        }
        return builder.append("]").toString();
    }
}
