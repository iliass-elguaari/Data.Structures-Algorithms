# Binary Trees

- every node has **at most 2 children**: a left child and a right child
- **full / proper**: every internal node has exactly 2 children
- **complete**: every level is full except maybe the last one, filled left to right
- **perfect**: every internal node has 2 children and all leaves are at the same depth

## traversals
- **preorder**: root, left, right
- **inorder**: left, root, right
- **postorder**: left, right, root
- breadth-first = level order
- from preorder + inorder you can rebuild the tree: the first in preorder is the root, then split the inorder around it
  - preorder A B D E C, inorder D B E A C -> A is the root, D B E is the left side, C the right. B is next in the preorder, so B is the left root with D and E under it

## counting nodes (full binary tree)
- leaves = internal + 1
- total = internal + leaves = 2i + 1
- 25 nodes -> 25 = 2i + 1 -> i = 12 internal, 13 leaves
- 201 nodes -> 100 internal, 101 leaves
- straight from n: leaves = (n + 1) / 2, internal = (n - 1) / 2. 303 nodes -> 152 leaves, 151 internal

## height
- complete binary tree with n nodes: h = floor(log2 n). 25 nodes -> h = 4
- height 4: minimum 2^4 = 16 nodes (complete), maximum 2^5 - 1 = 31 (perfect)
- perfect binary tree: the nodes double every level (1, 2, 4, 8), so total = 2^(h+1) - 1 and h = log2(n + 1) - 1
- complete binary tree: internal = ⌊n / 2⌋, leaves = ⌈n / 2⌉
- fewest nodes for height h: any binary tree h + 1 (a straight line), full 2h + 1, complete 2^h. h = 3 -> 4, 7, 8

## in an array (index from 0)
- left child of i = 2i + 1, right child = 2i + 2, parent = floor((i - 1) / 2)
- index 6 -> left 13, right 14, parent 2

## counting nodes recursively
- count(node) = count(left) + count(right) + 1, it's a postorder, O(n) since every node is visited once

## my handwritten pages
![binary trees and traversals](pages/binary-tree-traversals.jpg)
![node counts, height and array indexes](pages/binary-tree-properties.jpg)
![full, perfect and complete trees, node formulas](../review-sheet/pages/tree-types-and-formulas.jpg)
![perfect and complete tree formulas, fewest nodes for a height](../review-sheet/pages/perfect-and-complete-trees.jpg)
![rebuilding a tree from preorder + inorder](../review-sheet/pages/build-tree-from-traversals.jpg)
