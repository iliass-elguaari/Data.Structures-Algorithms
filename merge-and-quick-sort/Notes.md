# Merge Sort and Quick Sort

- both are **divide and conquer**: split the problem into smaller pieces, solve those, put the answers back together
- both beat the simple sorts ([insertion, selection, bubble](../simple-sorts/Notes.md) are O(n²))
- heap sort (from [heaps](../heaps/Notes.md)) is the other O(n log n) one

## merge sort
recursive algorithm:
1. **divide**: cut the list in half at mid = ⌊(l + h) / 2⌋
2. **recur**: merge sort each half (keep cutting until a piece has 1 element, which is already sorted)
3. **conquer**: **merge** the two sorted halves
```
MergeSort(l, h)
    if l < h
        mid = ⌊(l + h) / 2⌋
        MergeSort(l, mid)
        MergeSort(mid + 1, h)
        merge(l, mid, h)
```
- the merging happens on the way back up, like a **post-order** traversal of the tree of splits

example from my page: 9 3 7 5 6 4 8 2
```
split    [9 3 7 5]        [6 4 8 2]
split    [9 3] [7 5]      [6 4] [8 2]
merge    [3 9] [5 7]      [4 6] [2 8]
merge    [3 5 7 9]        [2 4 6 8]
merge    [2 3 4 5 6 7 8 9]
```

## how merging works
- compare the **first item** of each sorted list, move the smaller one to the output, repeat
- when one list runs out, copy over the leftovers of the other one

S1 = 1 9 17 19 23 28 31, S2 = 2 3 8 13 15 22 29
- 1 vs 2 -> 1, then 9 vs 2 -> 2, 9 vs 3 -> 3, 9 vs 8 -> 8, 9 vs 13 -> 9, 17 vs 13 -> 13, ...
- result: 1 2 3 8 9 13 15 17 19 22 23 28 29 31
```
merge(A, B)
    S = empty sequence                     (the output)
    while A and B both have items          (take the smaller first item, move it to S)
        if A.first() < B.first()
            S.insertLast(A.remove(A.first()))
        else
            S.insertLast(B.remove(B.first()))
    while A not empty: move the rest of A to S      (the leftovers)
    while B not empty: move the rest of B to S
    return S
```
- the tree of splits has **log n levels** and each level does **n** work merging -> **O(n log n) always** (best, average, worst)

### the whole tree drawn out
second example from my pages: 9 1 6 3 2 8 4 7
```
split    [9 1 6 3]              [2 8 4 7]
split    [9 1]   [6 3]          [2 8]   [4 7]
split    [9] [1] [6] [3]        [2] [8] [4] [7]
merge    [1 9]   [3 6]          [2 8]   [4 7]
merge    [1 3 6 9]              [2 4 7 8]
merge    [1 2 3 4 6 7 8 9]
```
- every level touches all 8 numbers once -> **O(n) per level**
- 8 -> 4 -> 2 -> 1, you can only halve 8 three times -> **O(log n) levels**
- levels × work per level = **O(n log n)**
- (on my page the [6] [3] merge says 6 3, it should be 3 6. the next line, 1 3 6 9, is right)
- needs an extra array to merge into -> **not in place**, O(n) extra space
- **stable**: equal values keep their order

## quick sort
- the idea: an element is in its **sorted position** if everything on its left is smaller and everything on its right is bigger
- pick a **pivot**, put it in its sorted position, then quick sort the left side and the right side

### non-in-place version (L, E, G)
1. pick a pivot (here the last element)
2. phase 1: scan every element left to right and distribute it into **smaller**, **equal**, **bigger**. keep doing it on each part
3. phase 2: when everything is split, join them back going up (smaller + equal + bigger)

example from my page: 8 3 7 2 9 4 5 (pivot 5)
```
pivot 5   smaller = [3 2 4]      bigger = [8 7 9]
pivot 4   [3 2] 4                pivot 9   [8 7] 9
pivot 2   2 [3]                  pivot 7   7 [8]
result    2 3 4 5 7 8 9
```

### in-place version (two pointers)
- same array, just pointers and swaps
- pivot = last element of the subarray
- **L** moves right, looking for a value **greater than or equal** to the pivot
- **R** moves left, looking for a value **smaller** than the pivot
- when both stop, **swap** them and keep going
- when L and R **cross**, swap the pivot with the element at L. the pivot is now in its sorted spot
- quick sort the left part and the right part again

example from my page: 85 24 63 45 17 31 96 50 (pivot 50)
```
L stops at 85, R stops at 31   swap   31 24 63 45 17 85 96 50
L stops at 63, R stops at 17   swap   31 24 17 45 63 85 96 50
L stops at 63, R stops at 45   crossed -> swap pivot with 63
                                      31 24 17 45 [50] 85 96 63
quick sort again:  [31 24 17 45]      [85 96 63]
```

### running time
- average **O(n log n)**: a decent pivot splits the list about in half
- worst **O(n²)**: the pivot is always the smallest or biggest (like the last element of an already sorted list), so every split is n-1 and 0
- fix: pick a **random pivot**, then the bad case almost never happens (that's why it's called a randomized algorithm)
- in place, so no extra array -> **fastest in practice** for big inputs
- **not stable**

## all the sorts side by side
```
                 worst       best        notes
selection sort   n²          n²          in place, few swaps
insertion sort   n²          n           in place, good for small or nearly sorted inputs
bubble sort      n²          n (opt.)    in place, rarely used
merge sort       n log n     n log n     NOT in place (O(n) extra), good for huge inputs
quick sort       n²          n log n     in place, average n log n, fastest in practice
heap sort        n log n     n log n     in place, fast for large inputs
```

## quick check
in-place quick sort on 27 8 32 14 6 25 19 20 (pivot 20). what does the array look like after the first partition?
answer: L stops at 27, R at 19 -> swap. L stops at 32, R at 6 -> swap. then they cross at 32 -> swap with the pivot:
19 8 6 14 **20** 25 27 32

## my handwritten pages
![Merge sort](pages/merge-sort.jpg)
![Merge sort tree: O(n) per level, O(log n) levels](pages/merge-sort-tree.jpg)
![How merging works](pages/merging.jpg)
![In-place quick sort](pages/in-place-quicksort.jpg)
