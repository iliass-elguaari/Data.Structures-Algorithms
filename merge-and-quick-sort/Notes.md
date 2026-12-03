# Merge Sort and Quick Sort

- both are **divide and conquer**: split the problem into smaller pieces, solve those, put the answers back together
- both beat the simple sorts (bubble, insertion, selection are O(n^2))
- heap sort (from [heaps](../heaps/Notes.md)) is the other O(n log n) one

## merge sort
1. **divide**: cut the list in half
2. **recur**: sort each half (keep cutting until a piece has 1 element, which is already sorted)
3. **conquer**: **merge** the two sorted halves, compare the front of each and take the smaller one each time

example: 38 27 43 3 9 82 10
```
split    [38 27 43 3]          [9 82 10]
split    [38 27] [43 3]        [9 82] [10]
merge    [27 38] [3 43]        [9 82] [10]
merge    [3 27 38 43]          [9 10 82]
merge    [3 9 10 27 38 43 82]
```
merging [3 27 38 43] with [9 10 82]: 3, then 9, then 10, then 27, 38, 43, then what's left (82)

- the tree of splits has **log n levels** and each level does **n** work merging -> **O(n log n) always** (best, average, worst)
- needs an extra array to merge into -> O(n) extra space
- **stable**: equal values keep their order

## quick sort
1. **pick a pivot** (here: the last element)
2. **partition**: L = smaller than the pivot, E = equal, G = bigger
3. sort L and G the same way, answer is L + E + G (no merge step needed)

example: 7 2 9 4 3 8 5 (pivot 5)
```
pivot 5   L = [2 4 3]     E = [5]   G = [7 9 8]
pivot 3   [2] 3 [4]                 pivot 8   [7] 8 [9]
result    2 3 4 5 7 8 9
```

- average **O(n log n)**: a decent pivot splits the list about in half
- worst **O(n^2)**: the pivot is always the smallest or biggest (like picking the last element of an already sorted list), so every split is n-1 and 0
- fix: pick a **random pivot** or the median of 3, then the bad case almost never happens
- can be done **in place** (swap around the pivot with two pointers) so it doesn't need the extra array, that's why it's usually faster in practice
- **not stable**

## side by side
```
              best        average     worst       extra space   stable
merge sort    n log n     n log n     n log n     O(n)          yes
quick sort    n log n     n log n     n^2         O(log n)      no
heap sort     n log n     n log n     n log n     O(1)          no
```

## quick question
quick sort with "last element as pivot" on 1 2 3 4 5 6: how many levels deep does it go, and what's the running time?
answer: 6 levels (each pivot is the biggest, so G is empty and L has everything else) -> O(n^2)
