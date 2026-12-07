# Hash Tables

- a map (key -> value) where get, put and remove are **O(1) on average**
- the trick: turn the key into an array index, so you jump straight to it instead of searching

## two steps: hash code, then compression
- **hash code map** h1: key -> integer. the number doesn't have to fit the table yet
- **compression map** h2: integer -> index in [0, N-1]
```
k = "cat"  ->  h1(k) = -2074 (hash code)  ->  h2(-2074) = 1 (table index)
```
- compression methods:
  - **division**: h2(y) = y mod N (N should be prime)
  - **MAD** (multiply, add, divide): h2(y) = (a·y + b) mod N

## hash code for strings: position matters
- just adding the letters is bad: cat = 99 + 97 + 116 = 312 and act = 97 + 99 + 116 = 312 -> **they collide**
- multiply by powers of a number (33) so the order counts:
  - cat = 99·33² + 97·33 + 116 = **111128**
  - act = 97·33² + 99·33 + 116 = **109016** -> different
- then compress: 111128 mod 13 = 4, 109016 mod 13 = 11
- another way (bits): each letter is 6 bits (A = 000001, B = 000010, ...), a 6-letter word is 36 bits. table of N = 2^9 = 512 slots -> keep the last 9 bits as the index. works but not the best compression

## collisions (two keys, same index)
two ways to deal with them:
- **separate chaining**: each slot holds a linked list
- **open addressing**: if the slot is taken, find another free slot inside the table itself (linear probing, quadratic probing, double hashing)

## 1. separate chaining
N = 5, h(k) = k mod 5, keys 7, 12, 22, 9
- 7 mod 5 = 2, 12 mod 5 = 2, 22 mod 5 = 2 -> all in slot 2: 7 -> 12 -> 22
- 9 mod 5 = 4
- cost = O(1) to compute h(k) and find the slot + walking the list
- **worst case**: all n keys land in the same slot -> **O(n)**
- **best case**: keys spread evenly -> **O(1 + n/N)**
- **load factor** α = n / N (average list length). if the table grows with n so n = O(N), then O(n/N) = **O(1)**

## 2. linear probing
- try h(k), then the next slot, then the next: h_i(k) = (h(k) + i) mod N
- **deleting**: don't empty the slot, mark it **AVAILABLE**. otherwise a search stops at the empty spot and says "not found" for a key that's further down
- issue: **primary clustering**, taken slots pile up next to each other

## 3. quadratic probing
- jumps get bigger: h_i(k) = (h(k) + i²) mod N, i = 0, 1, 2, ...
- example (N = 10, h(k) = k mod 10), inserting 23 when 3 and 4 are taken:
  - i = 0: 3 -> collision
  - i = 1: 3 + 1 = 4 -> collision
  - i = 2: 3 + 4 = 7 -> **store 23 at 7**
- fixes primary clustering, but:
  - it might **not visit every cell** in the table
  - it can create **secondary clustering** (keys with the same h(k) follow the same jumps)

## 4. double hashing
- improved linear probing: the **step size depends on the key**
- (h(k) + i·d(k)) mod N, with d(k) = q - (k mod q), q a prime smaller than N
- **always start with i = 0**

N = 11, q = 7, keys 22, 15, 33, 26, 44
```
22: 22 mod 11 = 0                                  -> slot 0
15: 15 mod 11 = 4                                  -> slot 4
33: 33 mod 11 = 0 taken,  d = 7 - (33 mod 7) = 2   -> 0 + 1·2 = slot 2
26: 26 mod 11 = 4 taken,  d = 7 - (26 mod 7) = 2   -> 4 + 1·2 = slot 6
44: 44 mod 11 = 0 taken,  d = 7 - (44 mod 7) = 5   -> 0 + 1·5 = slot 5
```
- advantages: no extra space, no primary clustering, no secondary clustering
- disadvantage: worst case is still O(n)

## load factor and resizing
- keep α low (around 0.5 for probing, under 1 for chaining). when it gets too high make a bigger array (about 2N, a prime) and **rehash** every key
- Java's HashMap uses chaining and resizes at 0.75

## where it's used
- HashMap / HashSet, counting things (word counts), caches, checking for duplicates in O(n)

## quick check
N = 11, q = 7, the table above. where does 25 go?
answer: 25 mod 11 = 3, slot 3 is free -> slot 3 (with i = 0 you never even need d(k))

## my handwritten pages
![Separate chaining, best and worst case](pages/separate-chaining.jpg)
![Open addressing: linear and quadratic probing](pages/open-addressing.jpg)
![Double hashing example](pages/double-hashing.jpg)
