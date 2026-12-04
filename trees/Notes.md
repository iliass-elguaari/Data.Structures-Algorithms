# Trees

- a tree stores data in a hierarchy (like a company: CEO -> president -> ...)
- it's recursive: a root with sub-trees under it

## words
- **root**: the top node, no parent
- **leaf** (external node): no children. **internal node**: has at least one child
- **siblings**: same parent. **ancestors**: parent, grandparent ... up to the root. **descendants**: everything below
- **depth of x**: number of edges from the root down to x (root = 0)
- **height of x**: number of edges on the longest path from x down to a leaf
- height of the tree = height of the root = biggest depth
- edges = nodes - 1

## traversals (general tree)
- **preorder**: visit the node, then its children left to right
- **postorder**: children first, then the node
- **breadth-first**: level by level, left to right (uses a queue)
- inorder only makes sense for binary trees (a node with 3+ children has no "middle")

## example (my page 2)
- depth of L = 3, height of the tree = 3
- descendants of D: E, F, L, M. ancestors of M: E, D, A

## my handwritten pages
![tree words](pages/tree-basics.jpg)
![depth, height and traversals](pages/depth-height-traversals.jpg)
