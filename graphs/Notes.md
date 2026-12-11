# Graphs

- G = (V, E): a set of vertices and a set of edges
- non-linear, no rules like a tree (no root, cycles are allowed)
- **directed** edge = ordered pair (u, v), (u, v) != (v, u). **undirected** edge = {u, v}

## properties (n = |V|, m = |E|)
- directed: 0 <= m <= n(n - 1). undirected: 0 <= m <= n(n - 1) / 2
- 10 vertices -> at most 10 · 9 / 2 = **45** edges undirected, 10 · 9 = **90** directed
- **sum of the degrees**: undirected = **2m** (every edge touches 2 vertices, so it's counted twice). directed: the out-degrees add up to **m**
- dense = lots of edges, sparse = few
- **path**: sequence of vertices where each pair is connected by an edge. **simple path**: no vertex repeats
- **cycle**: path that starts and ends at the same vertex. **simple cycle**: no repeats except start/end
- self loop = edge to itself, multi edge = more than one edge between the same 2 vertices

## 3 ways to store it
- **edge list**: a list of vertices + a list of edges. space O(n + m), but finding a vertex's edges means scanning all of them, O(m)
- **adjacency list**: each vertex keeps a list of its edges. space O(n + m). incidentEdges(v) = O(deg(v)), areAdjacent(v, w) = O(min(deg(v), deg(w)))
- **adjacency matrix**: n x n table, A[i][j] = 1 if there's an edge. space O(n^2) (lots of wasted 0s), areAdjacent = O(1), incidentEdges = O(n)

## my handwritten pages
![graph basics](pages/graph-basics.jpg)
![properties and the edge list](pages/properties-edge-list.jpg)
![adjacency matrix and list](pages/adjacency-matrix-list.jpg)
![properties table, DFS and BFS on a small tree](pages/graph-properties-dfs-bfs.jpg)
