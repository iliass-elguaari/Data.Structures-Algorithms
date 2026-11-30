import java.util.NoSuchElementException;

public class SinglyLinkedListTest {

    public static void main(String[] args) {
        SinglyLinkedList<Integer> empty = new SinglyLinkedList<>();
        Check.that(empty.isEmpty() && empty.size() == 0, "new list is empty");
        Check.equal("[]", empty.toString(), "empty list prints []");
        Check.throwsException(NoSuchElementException.class, empty::removeFirst, "removeFirst on empty list throws");
        Check.throwsException(NoSuchElementException.class, empty::removeLast, "removeLast on empty list throws");
        Check.throwsException(NoSuchElementException.class, empty::middle, "middle on empty list throws");

        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        list.addLast(2);
        list.addLast(3);
        list.addFirst(1);
        Check.equal("[1 -> 2 -> 3]", list.toString(), "addFirst and addLast keep order");
        Check.equal(3, list.size(), "size counts every add");
        Check.equal(1, list.first(), "first is the head");
        Check.equal(3, list.last(), "last is the tail");
        Check.equal(2, list.get(1), "get walks to the index");
        Check.throwsException(IndexOutOfBoundsException.class, () -> list.get(3), "get past the end throws");
        Check.throwsException(IndexOutOfBoundsException.class, () -> list.get(-1), "negative index throws");

        Check.equal(2, list.indexOf(3), "indexOf finds a value");
        Check.equal(-1, list.indexOf(9), "indexOf is -1 when missing");
        Check.that(list.contains(2) && !list.contains(9), "contains matches indexOf");

        list.reverse();
        Check.equal("[3 -> 2 -> 1]", list.toString(), "reverse flips the order");
        Check.equal(3, list.first(), "reverse moves the old tail to the head");
        Check.equal(1, list.last(), "reverse moves the old head to the tail");
        list.addLast(0);
        Check.equal("[3 -> 2 -> 1 -> 0]", list.toString(), "addLast still works after reverse (tail was updated)");

        Check.equal(0, list.removeLast(), "removeLast returns the tail");
        Check.equal(3, list.removeFirst(), "removeFirst returns the head");
        Check.equal("[2 -> 1]", list.toString(), "both removes shrink the list");

        Check.that(list.remove((Integer) 1), "remove(value) finds the tail value");
        Check.equal(2, list.last(), "removing the tail value moves tail back");
        list.addLast(5);
        Check.equal("[2 -> 5]", list.toString(), "addLast after removing the tail links correctly");
        Check.that(!list.remove((Integer) 42), "remove(value) is false when missing");

        SinglyLinkedList<String> words = new SinglyLinkedList<>();
        for (String w : new String[] {"a", "b", "c", "d", "e"}) {
            words.addLast(w);
        }
        Check.equal("c", words.middle(), "middle of an odd-length list");
        words.addLast("f");
        Check.equal("c", words.middle(), "middle of an even-length list is the first of the two");

        StringBuilder seen = new StringBuilder();
        for (String w : words) {
            seen.append(w);
        }
        Check.equal("abcdef", seen.toString(), "for-each visits every value in order");

        SinglyLinkedList<Integer> one = new SinglyLinkedList<>();
        one.addFirst(7);
        one.reverse();
        Check.equal(7, one.removeLast(), "single-element list reverses and empties cleanly");
        Check.that(one.isEmpty(), "list is empty after removing its only value");
        one.addLast(8);
        Check.equal(8, one.first(), "a list that was emptied can be reused");

        Check.finish();
    }
}
