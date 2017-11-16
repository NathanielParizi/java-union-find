# Union-find in Java

Union-find tracks connected components as undirected edges arrive. Initially each vertex is its own component. Vertex IDs range from zero through n − 1.

- **Find with path compression.** Follow parent links to the root, then walk the path again and point each visited vertex directly at that root.
- **Union by size.** If the roots differ, attach the smaller component's root to the larger one's root, update its size, and decrease the component count. If the roots match, return false because the vertices were already connected.
- **Connectivity.** Two vertices belong to the same component exactly when their roots match.

In the example, edges 0–1, 2–3, and 1–2 connect four vertices. Adding 0–3 then closes a cycle because those endpoints already share a component. Vertex 4 stays isolated, leaving two components.

## Big O complexity

| Operation | Time |
| --- | --- |
| Initialize n vertices | O(n) |
| Find, union, or connectivity check | O(α(n)) amortized |
| Read component count | O(1) |

α is the inverse Ackermann function, which grows extremely slowly. The amortized bound applies across a sequence of operations. A single find can take O(log n) before its path is compressed because union by size bounds tree height. The structure uses O(n) storage, and the iterative operations use O(1) additional space.

## Run

```sh
javac UnionFind.java
java UnionFind
```

Expected output

```text
Redundant edge: 0 - 3
0 and 3 connected: true
Components: 2
```
