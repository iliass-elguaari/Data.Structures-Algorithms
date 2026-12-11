# Dijkstra's Algorithm (shortest paths)

- finds the shortest distance from a start vertex to every other vertex in a weighted graph
- works on directed and undirected graphs, weights can't be negative

## how
1. d[start] = 0, every other d = ∞
2. pick the unvisited vertex with the smallest d
3. **relaxation**: for each edge (u, v), if d[u] + w(u, v) < d[v] then d[v] = d[u] + w(u, v)
4. mark it visited, repeat until everything is visited

## the formula
D(v) = min( D(v), D(u) + w(u, v) ): keep the old distance unless going through u is cheaper
- A -> C costs 10 straight, but A -> B -> C is 2 + 3 = 5, so the cheaper path wins

## example from my review (start at A)
edges: A-B 4, A-C 5, B-D 3, C-D 1, C-E 3, D-E 1
```
visit A    B:4  C:5  D:∞  E:∞
visit B    B:4  C:5  D:7  E:∞     (4 + 3)
visit C    B:4  C:5  D:6  E:8     (5 + 1 beats 7, 5 + 3)
visit D    B:4  C:5  D:6  E:7     (6 + 1 beats 8)
visit E    done: B 4, C 5, D 6, E 7
```

## example from my page (start at 1)
- 1 -> 2 is 2, so d[2] = 2. 2 -> 3 is 1, so d[3] = 3 (better than going 1 -> 3 directly)
- end: d[2] = 2, d[3] = 3, d[4] = 8, d[5] = 6, d[6] = 9
- a vertex with no edges coming in stays at ∞

## why it works: subpath optimality
- if the shortest path from s to t goes through u and v, then the piece from u to v is also a shortest path
- if there was a shorter way from u to v you'd just swap it in and get an even shorter s to t path, which can't happen
- so building shortest paths out of shorter shortest paths is safe, that's what dijkstra does

## the algorithm (with a priority queue)
```
for every vertex v: D(v) = ∞, P(v) = null      (nobody reached yet)
D(s) = 0                                      (start is 0)
Q = priority queue of all vertices, key = D(v)
while Q is not empty:
    u = Q.removeMin()                         (closest unfinished vertex, now it's final)
    for each neighbour v of u still in Q:
        if D(u) + w(u, v) < D(v):             (cheaper?)
            D(v) = D(u) + w(u, v)             (yes, new best distance)
            P(v) = u                          (remember where we came from)
            Q.decreaseKey(v, D(v))
```
- P(v) is how you get the actual path back: follow P from the end vertex back to s

## careful: negative edges
- once a vertex comes out of the queue it's final, a negative edge found later could have made it cheaper and dijkstra won't go back to fix it
- so no negative weights

## time
```
heap + adjacency list          O((n + m) log n)
heap + adjacency matrix        O(n^2 + m log n)
unsorted list + adj. list      O(n^2)
unsorted list + adj. matrix    O(n^2)
```
- heap + adjacency list is the best one for sparse graphs (few edges)
- on my review I wrote it as O(n log n): that's the same O((n + m) log n) when m is about 2n, so it only holds for sparse graphs
- for a dense graph (m close to n^2) the simple O(n^2) version is just as good

## my handwritten pages
![Dijkstra example](pages/dijkstra.jpg)
![Dijkstra table](pages/dijkstra-table.jpg)
![Subpath optimality, the algorithm and performance](pages/dijkstra-algorithm-and-performance.jpg)
![The rules and a full example](pages/dijkstra-review.jpg)
