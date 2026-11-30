import java.util.NoSuchElementException;

/**
 * Queue (first in, first out) built on a singly linked list.
 * Enqueue at the tail and dequeue at the head, so both are O(1).
 * (The other way round would make dequeue O(n), because removeLast has to walk.)
 */
public class LinkedQueue<E> {
    private final SinglyLinkedList<E> list = new SinglyLinkedList<>();

    public void enqueue(E value) {
        list.addLast(value);
    }

    public E dequeue() {
        if (list.isEmpty()) {
            throw new NoSuchElementException("queue is empty");
        }
        return list.removeFirst();
    }

    public E front() {
        if (list.isEmpty()) {
            throw new NoSuchElementException("queue is empty");
        }
        return list.first();
    }

    public int size() {
        return list.size();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }
}
