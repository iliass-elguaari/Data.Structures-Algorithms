# AVL Trees

- a BST where for every node, the heights of its two subtrees differ by **at most 1**
- balance factor = height(left) - height(right), has to be -1, 0 or 1
- height is always O(log n), so search, insert and remove are O(log n)

## insert
- insert like a normal BST
- go back up from the new node, the first node that's unbalanced gets fixed with a rotation

## the 4 cases
- **LL** (too heavy on the left of the left): one right rotation
- **RR** (right of the right): one left rotation
- **LR** (right of the left child): rotate the child left, then the node right
- **RL** (left of the right child): rotate the child right, then the node left
- example: 30, 20, 10 -> LL -> 20 becomes the root with 10 and 30
- example: 10, 30, 20 -> RL -> 20 becomes the root

## remove
- remove like a BST, then go up and fix every unbalanced node on the way (there can be more than one)

## my handwritten pages
![balance factor](pages/balance-factor.jpg)
![rotations](pages/rotations.jpg)
![insert 62 and deletions](pages/avl-insert-delete.jpg)
