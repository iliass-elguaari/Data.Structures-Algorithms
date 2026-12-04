# Binary Search Trees

- for every node: everything in the left subtree is smaller, everything in the right subtree is bigger
- **inorder traversal gives the keys sorted**

## search
- start at the root, go left if smaller, right if bigger, stop when found or you hit an empty spot
- O(h), h = height. balanced: O(log n). worst case (sorted inserts, looks like a line): O(n)

## insert
- search for the key, it lands on an empty spot, put it there
- insert 60 into the tree on my page: 60 > 40 go right, 60 < 69 go left, 60 > 54 go right, 60 < 66 go left -> new left child of 66

## remove
- leaf: just remove it
- one child: the child takes its place
- two children: replace it with the **inorder successor** (smallest in the right subtree), then remove that one

## my handwritten pages
![BST worksheet](pages/bst-traversals.jpg)
![insert and rebuilding from traversals](pages/bst-insert.jpg)
