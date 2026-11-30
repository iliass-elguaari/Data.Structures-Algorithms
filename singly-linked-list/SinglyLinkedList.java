import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * A singly linked list: each node holds a value and a reference to the next node.
 * Keeping both head and tail makes addFirst, addLast and removeFirst O(1).
 * removeLast is O(n) because a node can't see the one before it.
 */
public class SinglyLinkedList<E> implements Iterable<E> {

    private static class Node<E> {
        E value;
        Node<E> next;

        Node(E value, Node<E> next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node<E> head;
    private Node<E> tail;
    private int size;

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    /** O(1): the new node points at the old head. */
    public void addFirst(E value) {
        head = new Node<>(value, head);
        if (size == 0) {
            tail = head;
        }
        size++;
    }

    /** O(1) thanks to the tail reference. */
    public void addLast(E value) {
        Node<E> node = new Node<>(value, null);
        if (size == 0) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
        size++;
    }

    public E first() {
        if (isEmpty()) {
            throw new NoSuchElementException("list is empty");
        }
        return head.value;
    }

    public E last() {
        if (isEmpty()) {
            throw new NoSuchElementException("list is empty");
        }
        return tail.value;
    }

    /** O(1): move head forward one node. */
    public E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("list is empty");
        }
        E value = head.value;
        head = head.next;
        size--;
        if (size == 0) {
            tail = null;
        }
        return value;
    }

    /** O(n): walk to the node just before the tail. */
    public E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("list is empty");
        }
        if (size == 1) {
            return removeFirst();
        }
        Node<E> before = head;
        while (before.next != tail) {
            before = before.next;
        }
        E value = tail.value;
        before.next = null;
        tail = before;
        size--;
        return value;
    }

    /** O(n): follow next pointers index times. */
    public E get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index " + index + ", size " + size);
        }
        Node<E> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.value;
    }

    public int indexOf(E value) {
        int index = 0;
        for (Node<E> n = head; n != null; n = n.next) {
            if (value == null ? n.value == null : value.equals(n.value)) {
                return index;
            }
            index++;
        }
        return -1;
    }

    public boolean contains(E value) {
        return indexOf(value) != -1;
    }

    /** Removes the first node holding value. O(n). Returns false if it isn't there. */
    public boolean remove(E value) {
        Node<E> before = null;
        for (Node<E> n = head; n != null; before = n, n = n.next) {
            if (value == null ? n.value == null : value.equals(n.value)) {
                if (before == null) {
                    head = n.next;
                } else {
                    before.next = n.next;
                }
                if (n == tail) {
                    tail = before;
                }
                size--;
                return true;
            }
        }
        return false;
    }

    /**
     * Reverses the list in place with three pointers (previous, current, next).
     * Each node's arrow is flipped to point backwards. O(n) time, O(1) extra space.
     */
    public void reverse() {
        Node<E> previous = null;
        Node<E> current = head;
        tail = head;
        while (current != null) {
            Node<E> next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        head = previous;
    }

    /** Middle value using a slow and a fast pointer (the fast one moves two steps). */
    public E middle() {
        if (isEmpty()) {
            throw new NoSuchElementException("list is empty");
        }
        Node<E> slow = head;
        Node<E> fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.value;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            private Node<E> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public E next() {
                if (current == null) {
                    throw new NoSuchElementException();
                }
                E value = current.value;
                current = current.next;
                return value;
            }
        };
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (Node<E> n = head; n != null; n = n.next) {
            sb.append(n.value);
            if (n.next != null) {
                sb.append(" -> ");
            }
        }
        return sb.append("]").toString();
    }
}
