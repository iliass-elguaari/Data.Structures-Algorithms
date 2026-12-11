# Heaps

- **min-heap**: a complete binary tree where every parent is smaller than its children, so the smallest is at the root
- max-heap is the opposite
- stored in an array in BFS order (level by level): children of i at 2i + 1 and 2i + 2, parent at ⌊(i - 1) / 2⌋

## all 4 operations at a glance
```
operation              starts at                          moves      time
insert                 the new leaf                       up-heap    O(log n)
remove root            the root, after the last leaf      down-heap  O(log n)
                       is moved up to replace it
bottom-up construction the last internal node             down-heap  O(n)
                                                          on every internal node
top-down construction  an empty heap                      insert every key with up-heap   O(n log n)
```
- a heap is how you build a **priority queue**: the element with the highest priority (smallest key in a min-heap) is always at the root

## insert (up-heap)
- put the new key at the end (next free spot on the last level)
- while it's smaller than its parent, swap it up
- insert 1 into [2, 5, 3, 8, 6]: goes under 3, swap with 3, swap with 2 -> [1, 5, 2, 8, 6, 3]
- O(log n)

## remove min (down-heap)
- take the root, move the last key up to the root
- while it's bigger than a child, swap it with the **smaller** child
- O(log n)

## bottom-up construction
- put everything in the array as is
- start at the last parent ((n/2) - 1) and go backwards to the root, doing a down-heap on each one
- the leaves are already heaps on their own
- O(n), faster than inserting one by one (O(n log n))

## heap sort
- build a max-heap, then keep removing the max and putting it at the back of the array (with a min-heap you get it in reverse order)
- the array splits into a heap part (unsorted) and a sorted part that grows from the back
- O(n log n): O(n) to build the heap + O(n log n) for the n removals

## my handwritten pages
![insert and remove](pages/heap-insert-remove.jpg)
![bottom-up construction](pages/bottom-up-construction.jpg)
![heap sort and exercises](pages/heap-sort.jpg)
![heap in an array and upheap](../review-sheet/pages/heap-array-and-upheap.jpg)
![the 4 heap operations and their running times](pages/heap-operations-table.jpg)
![remove min, bottom-up and heap sort running times](pages/heap-running-times.jpg)
