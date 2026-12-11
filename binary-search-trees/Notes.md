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
- two children: replace it with the **inorder successor** (smallest in the right subtree) **or** the **inorder predecessor** (largest in the left subtree), then remove that one. both keep the BST rule

example from my review: 50, 30, 70, 20, 40, 60, 80, 35, 45, then delete 50
```
          50                       60                         45
        /    \                   /    \                     /    \
      30      70     successor   30      70    predecessor   30      70
     /  \    /  \      ->       /  \      \       ->       /  \    /  \
    20  40  60  80             20  40      80              20  40  60  80
        / \                        / \                         /
       35  45                     35  45                      35
```
- successor = 60 (go right once, then all the way left). it had no children so it just moves up
- predecessor = 45 (go left once, then all the way right). same idea

## a BST as a map
a map stores **unique keys with values** (no duplicate keys). 3 ways to build one:
```
                       get(k)     put(k, v)   remove(k)
unsorted linked list   O(n)       O(n)        O(n)       search one by one for the key
sorted array           O(log n)   O(n)        O(n)       binary search, but inserting/deleting shifts elements
BST                    O(h)       O(h)        O(h)       follow the path down, O(n) worst case if it's a line
```
- that O(n) worst case is why we balance it: an [AVL tree](../avl-trees/Notes.md) keeps h = O(log n), so it makes a good map

## my handwritten pages
![BST worksheet](pages/bst-traversals.jpg)
![insert and rebuilding from traversals](pages/bst-insert.jpg)
![deleting a node with 2 children: predecessor or successor](pages/deletion-review.jpg)
