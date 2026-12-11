# Review Sheet

My summary pages: the whole course squeezed onto a few pages so I can go over it fast. Each part links to the full notes.

## 3 things when evaluating an algorithm
- **correctness**: does it solve the problem?
- **efficiency**: how much time and memory does it need?
- **implementation**

## coding pattern -> complexity ([big-o](../big-o/Notes.md))
```
loop with i++                                   O(n)
loop with i *= 2                                O(log n)
two linear loops, nested                        O(n²)
two linear loops, one after the other           O(n)
linear loop with a logarithmic thing inside     O(n log n)
```
the one that tricks me:
```
for (i = 1; i < n; i *= 2)
    c += Sum(A, 0, i);
```
- n = 16: i goes 1, 2, 4, 8, then stops
- Sum(A, 0, i) does i work, so the total is 1 + 2 + 4 + 8 -> it grows like **O(n)**, not O(n log n)
- 2nd scenario: if every call did the **same** 16 work, it's 16 work done log 16 = 4 times -> **O(n log n)**

## stacks and queues ([stack](../stack/Notes.md), [queue](../queue/Notes.md))
- **stack, LIFO**: push, pop, top. last one in is the first one out
- **queue, FIFO**: enqueue at the back, dequeue at the front, first()
- **deque**: insert and remove at **both ends**: addFirst, addLast, removeFirst, removeLast
- **circular queue**: front = index of the next element to remove, rear is always the empty spot (where the next insert goes)
  - next index = (current index + 1) mod N, so it wraps back to 0

## lists ([singly linked list](../singly-linked-list/Notes.md))
- **array list**: access by index in **O(1)**
- **doubly linked list**: access by index is **O(n)** worst case (you walk to it), but if you already have a node reference (a position) it's **O(1)**
- **singly linked list**: each node only points forward, so you can only travel forward

## extendable arrays
when the array is full and we want to insert, make a bigger array and copy everything over. 2 strategies:
- **increase by 1**: copy every element from the previous array every single time you add
- **double the capacity**: copies happen way less often (after 1, 2, 4, 8, ... items)

## trees ([trees](../trees/Notes.md), [binary trees](../binary-trees/Notes.md))
- depth of the root is 0, then 1, 2, 3 going down. nodes with no children are **leaf nodes**
- **full binary tree**: every node has 0 or 2 children, no node can have exactly one
- **perfect binary tree**: every internal node has 2 children and all leaves are at the same depth
- **complete binary tree**: every level is filled except maybe the last one, which is filled from left to right

### formulas to master (full binary tree, n nodes)
- external (leaves) = (n + 1) / 2
- internal = (n - 1) / 2
- external = internal + 1
- 303 nodes -> internal = 302 / 2 = **151**, external = 304 / 2 = **152**

### perfect binary tree
- the number of nodes doubles every level: 2^0 = 1, 2^1 = 2, 2^2 = 4, 2^3 = 8
- height: h = log2(n + 1) - 1
- total nodes: 2^(h+1) - 1

### complete binary tree
- height = ⌊log2 n⌋. 4 nodes -> height 2
- internal nodes = ⌊n / 2⌋, external = ⌈n / 2⌉
- height h: minimum 2^h nodes, maximum 2^(h+1) - 1. height 2 -> 4 to 7, height 3 -> 8 to 15

### minimum nodes for height h
```
ordinary binary tree   h + 1     (just a line)          h = 3 -> 4
full binary tree       2h + 1                           h = 3 -> 7
complete binary tree   2^h                              h = 3 -> 8
```

## traversals and rebuilding a tree
- **preorder** rLR (root, left, right)
- **postorder** LRr (left, right, root)
- **inorder** LrR (left, root, right)

build the tree from preorder + inorder:
1. the first letter of the preorder is the root
2. find it in the inorder: everything on its left is the left subtree, everything on its right is the right subtree
3. do the same thing on each side

preorder A B D E C, inorder D B E A C
- A is the root. inorder splits into D B E (left) and C (right)
- left side: B comes first in the preorder so it's the root, D on its left, E on its right
```
      A
     / \
    B   C
   / \
  D   E
```
preorder M K B F T, inorder B K F M T -> M is the root, B K F on the left (K with B and F under it), T on the right

## heaps ([heaps](../heaps/Notes.md))
- a heap must be a **complete binary tree** and satisfy the **heap order property** (max or min)
- stored in an array in **BFS order** (level by level)
- left child 2i + 1, right child 2i + 2, parent ⌊(i - 1) / 2⌋
- **upheap bubbling** (insert): put the new key at the next available position, compare with the parent, swap if it's smaller, repeat

## the rest of my review
the last review pages went straight into their topics:
- [heaps](../heaps/Notes.md#all-4-operations-at-a-glance): the 4 operations and their running times in one table
- [binary search trees](../binary-search-trees/Notes.md#remove): deleting with the predecessor or successor, and a BST as a map
- [AVL trees](../avl-trees/Notes.md#examples-from-my-review): inserting 1 to 5 and 50, 20, 35, 70, 60
- [(2,4) trees](../multi-way-and-b-trees/Notes.md#24-tree-example-from-my-review): inserting 1 to 10, then transfer and fusion
- [graphs](../graphs/Notes.md#properties-n--v-m--e): degree sums and the most edges you can have
- [Dijkstra](../dijkstra/Notes.md#example-from-my-review-start-at-a): the rules and a full table
- [minimum spanning trees](../minimum-spanning-trees/Notes.md): Prim's and Kruskal's rules

## quick check
a full binary tree has 303 nodes. how many leaves?
answer: leaves = (n + 1) / 2 = 304 / 2 = **152** (and 151 internal, one less)

## my handwritten pages
![Evaluating algorithms, complexity patterns, stacks and queues](pages/complexity-stacks-queues.jpg)
![Lists and extendable arrays](pages/lists-and-extendable-arrays.jpg)
![Tree types and formulas](pages/tree-types-and-formulas.jpg)
![Perfect and complete binary trees](pages/perfect-and-complete-trees.jpg)
![Building a tree from its traversals](pages/build-tree-from-traversals.jpg)
![Heap in an array and upheap](pages/heap-array-and-upheap.jpg)
