import java.util.NoSuchElementException;

public class LinkedQueueTest {

    public static void main(String[] args) {
        LinkedQueue<String> queue = new LinkedQueue<>();
        Check.that(queue.isEmpty(), "new queue is empty");
        Check.throwsException(NoSuchElementException.class, queue::dequeue, "dequeue on empty queue throws");
        Check.throwsException(NoSuchElementException.class, queue::front, "front on empty queue throws");

        queue.enqueue("a");
        queue.enqueue("b");
        queue.enqueue("c");
        Check.equal(3, queue.size(), "size counts enqueues");
        Check.equal("a", queue.front(), "front is the first value in");
        Check.equal("a", queue.dequeue(), "dequeue returns the first value in (FIFO)");
        queue.enqueue("d");
        Check.equal("b", queue.dequeue(), "later enqueues wait their turn");
        Check.equal("c", queue.dequeue(), "order is kept");
        Check.equal("d", queue.dequeue(), "the last value in comes out last");
        Check.that(queue.isEmpty(), "queue is empty after dequeuing everything");

        queue.enqueue("e");
        Check.equal("e", queue.front(), "an emptied queue can be reused");

        Check.finish();
    }
}
