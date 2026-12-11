# Multi-way Search Trees, (2,4) Trees and B-Trees

## m-way search tree
- like a BST but a node can hold more than one key
- a node with k keys has k + 1 children, an m-way tree has at most m children and m - 1 keys
- keys in a node are sorted, child i holds the keys between key i-1 and key i
- no balance rules, so the height can be O(n)

## B-tree of order m
1. every node (not the root) has at least ceil(m/2) children
2. the root has at least 2 children
3. all leaves are at the same level
4. grows from the bottom up
- height is always O(log n)

## insert
- go down to the right leaf and add the key
- if the node is too full (**overflow**), split it: the middle key goes up to the parent
- 4-way tree with 10, 20, 40, 50: [10 20 40] can't fit 50 -> 40 goes up, [10 20] and [50] become its children

## (2,4) tree example from my review
a node can have at most m children and **m - 1 keys**, and **all leaves are at the same level**
insert 1 to 10 into an order 3 tree (max 3 - 1 = 2 keys per node):
```
1 2        -> 3 makes [1 2 3] overflow -> split, 2 goes up
2          -> later 4 goes up too: [2 4] with [1] [3] [5 6]
           -> 7 overflows [5 6 7] -> 6 goes up -> [2 4 6] overflows -> 4 goes up to a new root
           ...
end:              4
                /   \
              2       6 8
             / \    /  |  \
            1   3  5   7  9 10
```
- splitting at the top is the only way the tree gets taller, that's why every leaf stays at the same level

## delete (underflow)
- if the node gets too empty:
  - **transfer**: the sibling has a key to spare. parent key comes down, the sibling's closest key goes up
  - **fusion**: sibling has nothing to spare. pull the parent key down and merge with the sibling
- in a (2,4) tree: sibling is a 2-node (1 key) -> fusion. 3-node or 4-node -> transfer
- **try transfer first**, it's the priority. fusion only when no sibling next to it has a key to spare
- example: [20] has children [deleted] and [30 40]. the sibling has 2 keys -> transfer: 20 comes down, 30 goes up -> [30] with [20] and [40]
- example: [20] has children [deleted] and [30]. the sibling has only 1 key -> fusion: [20 30]
- a fusion takes a key away from the parent, so the parent can underflow too and the fix keeps going up

## my handwritten pages
![m-way search tree](pages/m-way-search-tree.jpg)
![B-tree rules and insert](pages/b-tree-insert.jpg)
![m-way vs B-tree, transfer and fusion](pages/delete-transfer-fusion.jpg)
![(2,4) tree: inserting 1 to 10](pages/two-four-insertion.jpg)
![(2,4) tree: more inserts, then transfer and fusion](pages/two-four-transfer-and-fusion.jpg)
