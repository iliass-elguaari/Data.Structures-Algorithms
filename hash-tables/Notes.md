# Hash Tables

- a map (key -> value) where get, put and remove are **O(1) on average**
- the trick: turn the key into an array index with a **hash function**, so you jump straight to it instead of searching

## how it works
- array of size N (the buckets)
- index = hash(key) % N
- a good hash spreads keys evenly over the array

## collisions (two keys, same index)
- they will happen, you have to deal with them
- **separate chaining**: each bucket holds a small list, colliding keys go in the same list
- **linear probing**: if the spot is taken, try the next one (i + 1, i + 2, ... wrapping around)

## example (N = 7, hash(k) = k % 7, linear probing)
insert 10, 17, 24, 5
- 10 % 7 = 3 -> slot 3
- 17 % 7 = 3 -> taken, try 4 -> slot 4
- 24 % 7 = 3 -> 3 taken, 4 taken -> slot 5
- 5 % 7 = 5 -> taken (24 is there) -> slot 6
```
index: 0  1  2  3   4   5   6
value: -  -  -  10  17  24  5
```
- searching for 24: start at 3, check 3, 4, 5 -> found. keys that collide pile up next to each other (clustering)

## load factor
- α = n / N (how full it is)
- keep it low (around 0.5 for probing, under 1 for chaining), when it gets too high make a bigger array (about 2N, a prime) and **rehash** every key
- removing with probing: don't just empty the slot, mark it as "deleted" or later searches stop too early

## worst case
- everything lands in the same bucket -> O(n), that's why the hash function matters
- Java's HashMap uses chaining and resizes at 0.75

## where it's used
- HashMap / HashSet, counting things (word counts), caches, checking for duplicates in O(n)
