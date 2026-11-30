# Data Structures and Algorithms

My notes and Java implementations for CSI2110 (Data Structures and Algorithms) at uOttawa. Each topic has its own folder with a `Notes.md` and the code, plus tests that check it.

## Concepts learned
- Singly linked lists ([notes](singly-linked-list/Notes.md), [code](singly-linked-list/SinglyLinkedList.java))
  - add/remove at both ends, get, indexOf, remove by value
  - reversing in place with three pointers
  - finding the middle with slow and fast pointers
- Stacks on a linked list ([notes](stack/Notes.md), [code](stack/LinkedStack.java))
  - balanced brackets checker
- Queues on a linked list ([notes](queue/Notes.md), [code](queue/LinkedQueue.java))

## To be added
- Array-based stack and circular queue
- Doubly linked lists
- Big-O analysis
- Heaps and priority queues (up-heap and down-heap bubbling)
- Binary trees and traversals (preorder, inorder, postorder, BFS)
- Binary search trees
- Hash tables
- Sorting algorithms

## Running the tests
Needs Java 17 or newer.

```bash
./run-tests.sh
```

It compiles every topic and runs each `*Test` class. The same script runs on GitHub Actions on every push.
