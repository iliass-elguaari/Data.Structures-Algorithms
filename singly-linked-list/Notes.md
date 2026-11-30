# Singly Linked Lists

- a bunch of nodes chained together
- each node = a value + a pointer to the next node
- keep a pointer to the **head** (first node), and a **tail** (last node) so adding at the end is fast
- last node points to null

```
head                    tail
[1]  ->  [2]  ->  [3]  ->  null
```

## vs arrays
- get(i) is slow (O(n)), you have to walk from the head
- adding/removing at the front is fast (O(1)), no shifting like in an array
- removing the last one is still O(n) because you need the node *before* the tail and you can't go backwards

## how the methods work
- addFirst: new node points to the old head, then head = new node
- addLast: tail.next = new node, tail = new node
- removeFirst: head = head.next
- removeLast: walk until node.next == tail, then cut it off
- if the list only has 1 node, head and tail are the same node, careful with this
- after removing the last thing, set tail = null too (easy to forget)

## reversing (3 pointers)
basically flip every arrow so it points backwards

```
prev = null
curr = head
while curr != null:
    next = curr.next   // save the rest first or you lose it
    curr.next = prev   // flip
    prev = curr
    curr = next
head = prev
```
O(n) and no extra list needed. old head becomes the tail.

## finding the middle
slow pointer moves 1, fast pointer moves 2. when fast hits the end, slow is in the middle.

## things to test
- empty list, 1 element, removing the tail, reusing the list after emptying it
