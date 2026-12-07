# Simple Sorts: Insertion, Selection, Bubble

- all three are **O(n²)** in the worst case, easy to write, fine for small arrays
- all three sort **in place** (no extra array)
- the array is split into a **sorted part** and an **unsorted part**, the sorted part grows each step (i color it green on my pages)

## insertion sort
1. work left to right
2. take each item and compare it to the items on its left
3. insert it in the right position (shift the bigger ones over)

example: 2 8 5 3 9 4
```
2 8 | 5 3 9 4     8 is fine
2 5 8 | 3 9 4     5 goes before 8
2 3 5 8 | 9 4     3 goes before 5
2 3 5 8 9 | 4     9 is fine
2 3 4 5 8 9       4 goes before 5
```
```
for i = 1 to n - 1
    temp = A[i]                      (insert A[i] into the sorted part A[0..i-1])
    j = i - 1
    while j >= 0 and A[j] > temp
        A[j + 1] = A[j]              (shift right)
        j = j - 1
    A[j + 1] = temp
```
- best case (already sorted): **O(n)**, every item is already in place
- worst case (reverse sorted): **O(n²)**

## selection sort
- each pass **selects the smallest item** from the unsorted part and swaps it to the end of the sorted part
- scan the whole unsorted part, keep updating the current minimum as you go

example: 2 8 5 3 9 4 1
```
1 | 8 5 3 9 4 2     swap 2 and 1
1 2 | 5 3 9 4 8     swap 8 and 2
1 2 3 | 5 9 4 8     swap 5 and 3
1 2 3 4 | 9 5 8
1 2 3 4 5 | 9 8
1 2 3 4 5 8 | 9
```
```
for i = 0 to n - 2
    s = i                            (index of the smallest so far)
    for j = i + 1 to n - 1           (look at everything on the right)
        if A[j] < A[s]
            s = j
    swap A[i] and A[s]
```
- **always O(n²)**, even if the array is already sorted, because you still scan everything to be sure it's the minimum
- does very few swaps (at most n - 1)

## bubble sort
- compare **neighbours**, swap them if they're out of order
- the biggest item **bubbles** to the right at the end of each pass, so the sorted part forms at the end
```
for j = 1 to n - 1                   (n - 1 passes: 7 items -> 6 passes at most)
    for i = 0 to n - j - 1           (each pass puts one more item in place on the right,
        if A[i] > A[i + 1]            so no need to compare those again)
            temp = A[i]              (temp so we don't lose the value when overwriting)
            A[i] = A[i + 1]
            A[i + 1] = temp
```
- worst case **O(n²)**
- **optimised bubble sort**: keep a boolean `swapped`. if a whole pass makes no swaps the array is sorted, stop -> best case **O(n)**

## side by side
```
                 worst    best           notes
selection sort   n²       n²             few swaps
insertion sort   n²       n (sorted)     good for small or nearly sorted arrays
bubble sort      n²       n (optimised)  rarely used, insertion sort does the same job better
```

## quick check
how many comparisons does selection sort make on 6 items?
answer: 5 + 4 + 3 + 2 + 1 = 15 (always, sorted or not) -> O(n²)

## my handwritten pages
![Insertion sort](pages/insertion-sort.jpg)
![Selection sort](pages/selection-sort.jpg)
![Bubble sort and optimised bubble sort](pages/bubble-sort.jpg)
