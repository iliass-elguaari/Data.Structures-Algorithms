# Data Structures and Algorithms

My notes on data structures and algorithms. Every topic has its own folder with my notes and pictures of the pages that matter. Linked lists, stacks and queues also have a Java implementation with tests.

**Handwritten by me.** I take all my notes by hand in GoodNotes. Every photo in this repo is a page from my own notebook. Most topics end with a "my handwritten pages" section showing the pages they were typed up from. Here's one of my pages (AVL tree rotations, [notes](avl-trees/Notes.md)):

<img src="avl-trees/pages/rotations.jpg" alt="One of my handwritten pages: AVL tree rotations" width="420">

## Concepts learned
- Big-O, Omega and Theta, analysing loops ([notes](big-o/Notes.md))
- Singly linked lists ([notes](singly-linked-list/Notes.md), [code](singly-linked-list/SinglyLinkedList.java))
- Stacks, with a balanced brackets checker ([notes](stack/Notes.md), [code](stack/LinkedStack.java))
- Queues, circular queues and deques ([notes](queue/Notes.md), [code](queue/LinkedQueue.java))
- Trees: depth, height, preorder / postorder / breadth-first ([notes](trees/Notes.md))
- Binary trees: traversals, node counts, array representation ([notes](binary-trees/Notes.md))
- Heaps: up-heap, down-heap, bottom-up construction, heap sort ([notes](heaps/Notes.md))
- Binary search trees ([notes](binary-search-trees/Notes.md))
- AVL trees and rotations ([notes](avl-trees/Notes.md))
- Multi-way search trees, (2,4) trees and B-trees ([notes](multi-way-and-b-trees/Notes.md))
- Graphs: edge list, adjacency list, adjacency matrix ([notes](graphs/Notes.md))
- Graph traversals: DFS and BFS ([notes](graph-traversals/Notes.md))
- Dijkstra's shortest path algorithm, why it works and how fast it is ([notes](dijkstra/Notes.md))
- Minimum spanning trees: Prim's and Kruskal's algorithms ([notes](minimum-spanning-trees/Notes.md))
- Hash tables: hash codes and compression, separate chaining, linear and quadratic probing, double hashing ([notes](hash-tables/Notes.md))
- Insertion, selection and bubble sort ([notes](simple-sorts/Notes.md))
- Merge sort and quick sort: divide and conquer, merging, in-place partitioning, all sorts compared ([notes](merge-and-quick-sort/Notes.md))
- Bucket sort, lexicographic sort and radix sort ([notes](bucket-and-radix-sort/Notes.md))
- Review sheet: my summary of all of the above on a few pages, with the tree formulas ([notes](review-sheet/Notes.md))

## Running the tests
For the topics with code. Needs Java 17 or newer.

```bash
./run-tests.sh
```

It compiles every topic and runs each `*Test` class. The same script runs on GitHub Actions on every push.
