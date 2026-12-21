public interface SimpleStack<T> {
    void push(T item);
    T pop();     // yığın boşsa NoSuchElementException
    T peek();    // yığın boşsa NoSuchElementException
    boolean isEmpty();
    int size();
}
