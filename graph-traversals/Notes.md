# Graph Traversals (DFS and BFS)

## DFS (depth-first search)
- go to the first unvisited neighbour and keep going deep until you're stuck, then back up and try the next one
- uses a **stack** (or recursion)
- on a tree it looks like preorder
- edges label as DISCOVERY (to a new vertex) or BACK (to an ancestor already on the path)

## BFS (breadth-first search)
- visit all the neighbours first, then their neighbours, level by level
- uses a **queue**
- on a tree it looks like level order
- edges label as DISCOVERY or CROSS (to a vertex on the same level or the next one)
- gives the path with the fewest edges

## both
- O(n + m) with an adjacency list
- mark every vertex and edge UNEXPLORED first, then run from every vertex still unexplored so every island (connected component) gets visited. the number of runs = number of components

## path finding with DFS
- push a vertex when you step onto it, pop it when you back out of a dead end
- when you reach the target the stack is the path (find 2 -> 6 gave 2, 1, 5, 4, 6)

## my handwritten pages
![DFS and BFS](pages/dfs-bfs.jpg)
![path finding and the BFS algorithm](pages/path-finding-bfs.jpg)
![back edges and cross edges](pages/back-cross-edges.jpg)
