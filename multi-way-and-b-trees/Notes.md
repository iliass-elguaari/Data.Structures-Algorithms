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

## delete (underflow)
- if the node gets too empty:
  - **transfer**: the sibling has a key to spare. parent key comes down, the sibling's closest key goes up
  - **fusion**: sibling has nothing to spare. pull the parent key down and merge with the sibling
- in a (2,4) tree: sibling is a 2-node (1 key) -> fusion. 3-node or 4-node -> transfer

## my handwritten pages
![m-way search tree](pages/m-way-search-tree.jpg)
![B-tree rules and insert](pages/b-tree-insert.jpg)
![m-way vs B-tree, transfer and fusion](pages/delete-transfer-fusion.jpg)
