# Minimum Spanning Trees

- **spanning tree** of a graph G = (V, E): keeps **all the vertices**, uses only some edges, **no cycles**, still connected
- it always has exactly **|V| - 1 edges** (6 vertices -> 5 edges)
- **minimum (cost) spanning tree (MST)**: the spanning tree with the smallest total weight
- used for: cheapest way to connect cities with cable / roads / pipes, network design

## how many spanning trees
- a 6-vertex cycle (1-2-3-4-5-6-1) has |E| = 6, pick 5 of them: 6C5 = **6** spanning trees (remove any one edge)
- with more edges: count all the ways to pick |V| - 1 edges, then remove the picks that make a cycle
- careful, the shortcut on my page (|E| C |V|-1 minus the number of cycles) is only a rough idea. for my second graph (the hexagon plus the edge 3-5):
  - 7C5 = 21 ways to pick 5 edges
  - picks that contain the triangle 3-4-5: 2 more edges from the other 4 -> 4C2 = 6
  - picks that contain the 5-cycle 1-2-3-5-6: exactly 1
  - so 21 - 6 - 1 = **14** spanning trees, not 21 - 2 = 19

## small example from my page
4 vertices, edges 1-2 (5), 1-4 (4), 2-4 (2), 2-3 (3), 4-3 (6)
- three different spanning trees cost 14, 13 and 9
- MST = 2-4, 2-3, 1-4 -> **cost 9**

smallest example from my review: A-B 2, A-C 6, A-D 8, B-D 4, C-D 3 -> MST = A-B, B-D, C-D, total 2 + 4 + 3 = **9**

## 1. Prim's algorithm
- grow **one tree** from a start: always add the cheapest edge that connects the tree to a new vertex
- start with the smallest edge in the graph (or any vertex)
- it's very close to dijkstra, the one difference: prim picks the cheapest **edge** into the tree, dijkstra picks the shortest **total distance** from the start

rules:
1. start at any vertex
2. look at all the edges connecting a vertex inside the tree to a vertex outside
3. choose the cheapest one
4. add that edge and its new vertex, repeat

my graph (7 vertices): 1-2 28, 1-6 10, 2-3 16, 2-7 14, 3-4 12, 4-5 22, 4-7 18, 5-6 25, 5-7 24
```
start  1-6 (10)                 tree {1,6}
add    6-5 (25)  beats 1-2 (28)  tree {1,6,5}
add    5-4 (22)                 tree {1,6,5,4}
add    4-3 (12)
add    3-2 (16)
add    2-7 (14)
cost = 10 + 25 + 22 + 12 + 16 + 14 = 99, 6 edges
```
- time: O(n^2) simple, O((n + m) log n) with a heap (like dijkstra)

## 2. Kruskal's algorithm
rules:
1. sort all the edges by increasing weight
2. select the cheapest remaining edge
3. skip it if it creates a cycle
4. stop when you have n - 1 edges
- the picked edges can be in separate pieces at first, they join up at the end
```
10 (1-6) take    12 (3-4) take    14 (2-7) take    16 (2-3) take
18 (4-7) skip, 4-3-2-7 are already connected -> cycle
22 (4-5) take    24 (5-7) skip, cycle
25 (5-6) take -> 6 edges, done
cost = 99   (same MST as prim)
```
- time: O(|V| |E|) if you search for the smallest edge every time
- with a min heap (or sorting first) you don't have to search: O(m log m) = O(m log n)
- checking "does it make a cycle" fast: keep track of which piece each vertex is in (union-find)

## prim vs kruskal
- prim: one tree that grows, good for dense graphs
- kruskal: a forest that merges, good for sparse graphs (works off the edge list)
- both give a minimum spanning tree (if all weights are different the MST is unique, so they give the same one)

## quick question
in kruskal, the next smallest edge connects two vertices that are already in the same piece. take it or skip it?
answer: skip it, it would make a cycle

## my handwritten pages
![Spanning trees and how many there are](pages/spanning-trees.jpg)
![Prim and Kruskal](pages/prim-and-kruskal.jpg)
![MST definition and Prim's rules](pages/mst-and-prim-rules.jpg)
![Kruskal's rules](pages/kruskal-rules.jpg)
