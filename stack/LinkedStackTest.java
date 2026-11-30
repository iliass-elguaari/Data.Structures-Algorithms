import java.util.EmptyStackException;

public class LinkedStackTest {

    public static void main(String[] args) {
        LinkedStack<Integer> stack = new LinkedStack<>();
        Check.that(stack.isEmpty(), "new stack is empty");
        Check.throwsException(EmptyStackException.class, stack::pop, "pop on empty stack throws");
        Check.throwsException(EmptyStackException.class, stack::peek, "peek on empty stack throws");

        stack.push(1);
        stack.push(2);
        stack.push(3);
        Check.equal(3, stack.size(), "size counts pushes");
        Check.equal(3, stack.peek(), "peek shows the last value pushed");
        Check.equal(3, stack.size(), "peek does not remove");
        Check.equal(3, stack.pop(), "pop returns the last value pushed (LIFO)");
        Check.equal(2, stack.pop(), "pop goes backwards through the pushes");
        stack.push(9);
        Check.equal(9, stack.pop(), "a push after pops goes on top");
        Check.equal(1, stack.pop(), "the first value pushed comes out last");
        Check.that(stack.isEmpty(), "stack is empty after popping everything");

        Check.that(LinkedStack.isBalanced("a(b[c]{d})e"), "nested brackets are balanced");
        Check.that(LinkedStack.isBalanced(""), "empty text is balanced");
        Check.that(!LinkedStack.isBalanced("(]"), "mismatched pair is not balanced");
        Check.that(!LinkedStack.isBalanced("(()"), "unclosed bracket is not balanced");
        Check.that(!LinkedStack.isBalanced("())"), "extra closing bracket is not balanced");
        Check.that(!LinkedStack.isBalanced("([)]"), "crossed pairs are not balanced");

        Check.finish();
    }
}
