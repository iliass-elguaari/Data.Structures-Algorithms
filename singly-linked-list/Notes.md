# Singly Linked Lists

## Idea
- A chain of **nodes**. Each node stores a value and a reference to the **next** node.
- The list keeps a reference to the **head** (first node). Keeping a **tail** too makes adding at the end O(1).
- The last node's `next` is `null`.

```
head                     tail
 |                        |
[1| ]-->[2| ]-->[3| ]-->null
```

## Compared to an array
| | Array | Singly linked list |
|---|---|---|
| Get by index | O(1) | O(n), you have to walk |
| Add/remove at the front | O(n), shift everything | O(1) |
| Add at the end | O(1) amortized | O(1) with a tail |
| Remove at the end | O(1) | O(n), you need the node *before* the tail |
| Memory | one block, can waste capacity | an extra pointer per element |

## Operations
- **addFirst(v)**: `head = new Node(v, head)`. If the list was empty, tail = head too.
- **addLast(v)**: `tail.next = new node; tail = new node`. Empty list: head and tail both become the node.
- **removeFirst()**: `head = head.next`. If the list is now empty, set tail to null (easy to forget).
- **removeLast()**: walk until `node.next == tail`, then cut it off. That walk is why it's O(n).
- **remove(v)**: track the node *before* the match so you can do `before.next = match.next`. Fix tail if you removed the last node.

## Reverse in place (three pointers)
Flip every arrow so it points backwards. Keep `previous`, `current` and `next`:

```
previous = null, current = head
while current != null:
    next = current.next      // save the rest of the list
    current.next = previous  // flip the arrow
    previous = current       // move both forward
    current = next
head = previous
```
O(n) time, O(1) extra space. The old head becomes the new tail.

## Find the middle (slow/fast pointers)
Move `slow` one step and `fast` two steps. When `fast` reaches the end, `slow` is in the middle. One pass, no need to know the size.

## Edge cases to always test
- empty list (remove throws), one element (head == tail), removing the tail, using the list again after emptying it.
