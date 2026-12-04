# Binary Trees

- every node has **at most 2 children**: a left child and a right child
- **full / proper**: every internal node has exactly 2 children
- **complete**: every level is full except maybe the last one, filled left to right

## traversals
- **preorder**: root, left, right
- **inorder**: left, root, right
- **postorder**: left, right, root
- breadth-first = level order
- from preorder + inorder you can rebuild the tree: the first in preorder is the root, then split the inorder around it

## counting nodes (full binary tree)
- leaves = internal + 1
- total = internal + leaves = 2i + 1
- 25 nodes -> 25 = 2i + 1 -> i = 12 internal, 13 leaves
- 201 nodes -> 100 internal, 101 leaves

## height
- complete binary tree with n nodes: h = floor(log2 n). 25 nodes -> h = 4
- height 4: minimum 2^4 = 16 nodes (complete), maximum 2^5 - 1 = 31 (perfect)

## in an array (index from 0)
- left child of i = 2i + 1, right child = 2i + 2, parent = floor((i - 1) / 2)
- index 6 -> left 13, right 14, parent 2

## counting nodes recursively
- count(node) = count(left) + count(right) + 1, it's a postorder, O(n) since every node is visited once

## my handwritten pages
![binary trees and traversals](pages/binary-tree-traversals.jpg)
![node counts, height and array indexes](pages/binary-tree-properties.jpg)
