# Data Structures and Algorithms

My notes on data structures and algorithms, from Big-O to graphs, hashing and sorting. Linked lists, stacks and queues also have a Java implementation with tests.

[![Tests](https://github.com/iliass-elguaari/Data.Structures-Algorithms/actions/workflows/tests.yml/badge.svg)](https://github.com/iliass-elguaari/Data.Structures-Algorithms/actions/workflows/tests.yml) ![Topics](https://img.shields.io/badge/topics-19-informational) ![Java 17](https://img.shields.io/badge/Java-17-orange) ![Notes](https://img.shields.io/badge/notes-handwritten-yellow)

**Handwritten by me.** I take all my notes by hand in GoodNotes, and every photo in this repo is a page from my own notebook. Each topic folder has a `Notes.md` that types the page up in plain words, usually with a small example and a quick question to check I get it, and ends with the handwritten pages it came from. The notebook is finished: every topic is in, and the last pages of my final review are folded into the topics they belong to. Short on time? Start with the [review sheet](review-sheet/Notes.md), my summary of everything on a few pages.

## A few of my pages

<table>
<tr>
<td width="50%" valign="top">
<a href="avl-trees/Notes.md"><img src="avl-trees/pages/rotations.jpg" alt="My handwritten page: AVL tree rotations" width="100%"></a>
<p><b>AVL tree rotations</b><br>When an insert or delete makes one side two levels taller, a single or double rotation puts the tree back in balance, so search stays O(log n).<br><a href="avl-trees/Notes.md">Read the notes →</a></p>
</td>
<td width="50%" valign="top">
<a href="binary-search-trees/Notes.md"><img src="binary-search-trees/pages/deletion-review.jpg" alt="My handwritten page: Deleting from a binary search tree" width="100%"></a>
<p><b>Deleting from a binary search tree</b><br>A node with two children is replaced by its inorder predecessor (largest on the left) or its inorder successor (smallest on the right), so the BST rule still holds.<br><a href="binary-search-trees/Notes.md">Read the notes →</a></p>
</td>
</tr>
<tr>
<td width="50%" valign="top">
<a href="graph-traversals/Notes.md"><img src="graph-traversals/pages/dfs-bfs.jpg" alt="My handwritten page: DFS and BFS" width="100%"></a>
<p><b>DFS and BFS</b><br>Depth-first goes as deep as it can with a stack, breadth-first goes level by level with a queue. With an adjacency list both run in O(n + m).<br><a href="graph-traversals/Notes.md">Read the notes →</a></p>
</td>
<td width="50%" valign="top">
<a href="minimum-spanning-trees/Notes.md"><img src="minimum-spanning-trees/pages/prim-and-kruskal.jpg" alt="My handwritten page: Prim's and Kruskal's algorithms" width="100%"></a>
<p><b>Prim's and Kruskal's algorithms</b><br>Two ways to connect every vertex for the lowest total cost: Prim grows one tree, Kruskal takes the smallest edge left and skips any that would make a cycle.<br><a href="minimum-spanning-trees/Notes.md">Read the notes →</a></p>
</td>
</tr>
</table>

## Topics

### Foundations

| Topic | What it covers |
|---|---|
| [Big-O](big-o/Notes.md) | Big-O, Omega and Theta, analysing loops |

### Lists, stacks and queues

| Topic | What it covers | Code |
|---|---|---|
| [Singly linked lists](singly-linked-list/Notes.md) | vs arrays, how the methods work, reversing with 3 pointers, finding the middle | [Java](singly-linked-list/SinglyLinkedList.java) |
| [Stacks](stack/Notes.md) | LIFO, with a balanced brackets checker | [Java](stack/LinkedStack.java) |
| [Queues](queue/Notes.md) | FIFO, circular queues and deques | [Java](queue/LinkedQueue.java) |

### Trees

| Topic | What it covers |
|---|---|
| [Trees](trees/Notes.md) | depth, height, preorder / postorder / breadth-first |
| [Binary trees](binary-trees/Notes.md) | full, perfect and complete trees, node count formulas, rebuilding a tree from its traversals, array representation |
| [Heaps](heaps/Notes.md) | priority queues, up-heap, down-heap, bottom-up vs top-down construction, heap sort, all running times in one table |
| [Binary search trees](binary-search-trees/Notes.md) | search, insert, remove with the inorder predecessor or successor, using a BST as a map |
| [AVL trees](avl-trees/Notes.md) | balance factor, the 4 rotations, worked inserts, why an AVL tree makes a good map |
| [Multi-way and B-trees](multi-way-and-b-trees/Notes.md) | multi-way search trees, (2,4) trees and B-trees, splitting on overflow, transfer and fusion on underflow |

### Graphs

| Topic | What it covers |
|---|---|
| [Graphs](graphs/Notes.md) | edge counts and degree sums, edge list, adjacency list, adjacency matrix |
| [Graph traversals](graph-traversals/Notes.md) | DFS and BFS, path finding, back and cross edges |
| [Dijkstra](dijkstra/Notes.md) | shortest paths step by step, why it works and how fast it is |
| [Minimum spanning trees](minimum-spanning-trees/Notes.md) | Prim's and Kruskal's algorithms, their rules and running times |

### Hashing

| Topic | What it covers |
|---|---|
| [Hash tables](hash-tables/Notes.md) | hash codes and compression, separate chaining, linear and quadratic probing, double hashing |

### Sorting

| Topic | What it covers |
|---|---|
| [Simple sorts](simple-sorts/Notes.md) | insertion, selection and bubble sort |
| [Merge sort and quick sort](merge-and-quick-sort/Notes.md) | divide and conquer, merging, in-place partitioning, all sorts compared |
| [Bucket and radix sort](bucket-and-radix-sort/Notes.md) | bucket sort, lexicographic sort and radix sort |

### Review

| Topic | What it covers |
|---|---|
| [Review sheet](review-sheet/Notes.md) | my summary of all of the above on a few pages, with the tree formulas |

## Running the tests
For the topics with code. Needs Java 17 or newer.

```bash
./run-tests.sh
```

It compiles every topic and runs each `*Test` class. The same script runs on GitHub Actions on every push.
