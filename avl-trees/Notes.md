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
- the way I remember it: call the 3 nodes x < y < z. whatever case it is, **y ends up in the middle** with x on the left and z on the right

## examples from my review
insert 1, 2, 3, 4, 5
```
1, 2, 3 -> RR at 1 -> 2 is the root (1, 3)
4, 5    -> RR at 3 -> 4 takes 3's spot (3, 5)
end:        2
          /   \
         1     4
              / \
             3   5
```
insert 50, 20, 35, 70, 60
```
50, 20, 35 -> LR at 50 -> 35 is the root (20, 50)
70, 60     -> 50 is unbalanced, 60 went left of its right child -> RL -> 60 takes 50's spot (50, 70)
end:        35
          /    \
        20      60
               /  \
             50    70
```
- an AVL tree is a balanced BST, so it's a good **map** (it holds keys and values, get / put / remove all O(log n))

## remove
- remove like a BST, then go up and fix every unbalanced node on the way (there can be more than one)

## my handwritten pages
![balance factor](pages/balance-factor.jpg)
![rotations](pages/rotations.jpg)
![insert 62 and deletions](pages/avl-insert-delete.jpg)
![maps, balance factor and the 4 rotations with x, y, z](pages/maps-and-four-rotations.jpg)
