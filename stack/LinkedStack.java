import java.util.EmptyStackException;

/**
 * Stack (last in, first out) built on a singly linked list.
 * The top of the stack is the head of the list, so push and pop are both O(1).
 */
public class LinkedStack<E> {
    private final SinglyLinkedList<E> list = new SinglyLinkedList<>();

    public void push(E value) {
        list.addFirst(value);
    }

    public E pop() {
        if (list.isEmpty()) {
            throw new EmptyStackException();
        }
        return list.removeFirst();
    }

    public E peek() {
        if (list.isEmpty()) {
            throw new EmptyStackException();
        }
        return list.first();
    }

    public int size() {
        return list.size();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    /** Classic stack use: every closing bracket must match the most recent opening one. */
    public static boolean isBalanced(String text) {
        LinkedStack<Character> open = new LinkedStack<>();
        for (char c : text.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                open.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (open.isEmpty()) {
                    return false;
                }
                char top = open.pop();
                if ((c == ')' && top != '(') || (c == ']' && top != '[') || (c == '}' && top != '{')) {
                    return false;
                }
            }
        }
        return open.isEmpty();
    }
}
