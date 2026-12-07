# Bucket Sort, Lexicographic Sort and Radix Sort

- these don't **compare** elements at all, they **distribute** them into buckets by their key
- that's how they beat O(n log n): they're about **O(n)** when the keys are small numbers

## bucket sort
1. make the buckets (an array B of N lists)
2. put each element in the bucket for its key
3. go through the buckets in order and take everything out -> sorted

keys (4,a) (2,b) (7,c) (2,d) (0,e) (4,f), buckets 0 to 7
```
0: (0,e)
2: (2,b) -> (2,d)
4: (4,a) -> (4,f)
7: (7,c)
result: (0,e) (2,b) (2,d) (4,a) (4,f) (7,c)
```
- **stable**: (2,b) was before (2,d) and stays before it. this matters for radix sort
- same thing with names: bucket by first letter, Alice / Adam / Ana all go in bucket A

### keys that don't start at 0
- if the keys are in a range [a, b], use **B[k - a]**, where a is the smallest key
- keys 51 to 55: only 55 - 51 + 1 = 5 buckets, not 56
- (51,d) goes in B[51 - 51] = B[0], (54,a) goes in B[54 - 51] = B[3]

### decimal keys
- 0.78 0.17 0.39 0.26 0.72 0.94 0.21 0.12 0.23 0.68 -> n = 10, so 10 buckets
- bucket = ⌊k × 10⌋, so 0.23 -> bucket 2
- if a bucket gets more than one item, **sort it with insertion sort**, then join the buckets
- result: 0.12 0.17 0.21 0.23 0.26 0.39 0.68 0.72 0.78 0.94

## lexicographic order
- comparing tuples like words in a dictionary: key 1 is the **most important**, then key 2, the last key is the **least important**
- (1,2,3) vs (2,5,3) -> (2,5,3) is bigger (first key already decides)
- (3,5,2) vs (3,5,7) -> (3,5,7) is bigger (first two tie, last key decides)

### lexicographic sort
- **start with the last key**, then the one before, ..., end with the first key. each pass is a stable bucket sort

sort (7,4,6) (5,1,5) (2,4,6) (2,1,4) (3,2,4)
```
by key 3:  (2,1,4) (3,2,4) (5,1,5) (7,4,6) (2,4,6)
by key 2:  (2,1,4) (5,1,5) (3,2,4) (7,4,6) (2,4,6)
by key 1:  (2,1,4) (2,4,6) (3,2,4) (5,1,5) (7,4,6)
```
- it works because the sort is stable: ties on key 1 stay in the order the earlier passes gave them

## radix sort
- **radix sort = lexicographic sort using bucket sort for each digit**
- numbers with d digits, each digit has N possible values (decimal: 0-9 so N = 10)
- bucket by the **last digit** first, take them out **FIFO** (first in, first out), then the next digit, ...

decimal, d = 2: 75 12 54 13 14 87 45 17
```
by last digit:   12 13 54 14 75 45 87 17
by first digit:  12 13 14 17 45 54 75 87
```

binary (N = 2, just bucket 0 and bucket 1): [1001, 0010, 1101, 0001, 1110]
```
by 4th digit:  0010 1110 1001 1101 0001
by 3rd digit:  1001 1101 0001 0010 1110
by 2nd digit:  1001 0001 0010 1101 1110
by 1st digit:  0001 0010 1001 1101 1110
```
- running time: d passes, each one is O(n + N) -> **O(d(n + N))**, which is **O(n)** when d and N are small
- strings work too: turn letters into numbers (a = 1, ..., z = 26), so "cart" = (3, 1, 18, 20), then sort the characters from last to first

## quick check
radix sort 36 21 93 24 by hand. what's the order after the first pass?
answer: bucket by the last digit: 21 (1), 93 (3), 24 (4), 36 (6) -> 21 93 24 36. second pass by the first digit -> 21 24 36 93

## my handwritten pages
![Bucket sort](pages/bucket-sort.jpg)
![Lexicographic sort](pages/lexicographic-sort.jpg)
![Decimal and binary radix sort](pages/radix-sort.jpg)
