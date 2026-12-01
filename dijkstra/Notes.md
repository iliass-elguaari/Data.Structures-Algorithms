# Dijkstra's Algorithm (shortest paths)

- finds the shortest distance from a start vertex to every other vertex in a weighted graph
- works on directed and undirected graphs, weights can't be negative

## how
1. d[start] = 0, every other d = ∞
2. pick the unvisited vertex with the smallest d
3. **relaxation**: for each edge (u, v), if d[u] + w(u, v) < d[v] then d[v] = d[u] + w(u, v)
4. mark it visited, repeat until everything is visited

## example from my page (start at 1)
- 1 -> 2 is 2, so d[2] = 2. 2 -> 3 is 1, so d[3] = 3 (better than going 1 -> 3 directly)
- end: d[2] = 2, d[3] = 3, d[4] = 8, d[5] = 6, d[6] = 9
- a vertex with no edges coming in stays at ∞

## time
- simple version (look through all of them for the smallest d each time): O(n^2)
- with a heap as a priority queue: O((n + m) log n)

## pages
![Dijkstra example](pages/dijkstra.jpg)
![Dijkstra table](pages/dijkstra-table.jpg)
