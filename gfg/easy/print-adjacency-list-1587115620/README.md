# Graph Adjacency List Traversal

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an undirected graph with  **V** nodes represented by 2d array **edges[][]**, create and return an adjacency list of the graph. 0-based indexing is followed everywhere.

 **Example 1:** 

```
Input: V = 5, edges = [[0,1], [0,4], [4,1], [4,3], [1,3], [1,2], [3,2]]

Output: [[1, 4], [0, 2, 3, 4], [1, 3], [1, 2, 4], [0, 1, 3]]
Explanation:
Node 0 is connected to 1 and 4.
Node 1 is connected to 0,2,3 and 4.
Node 2 is connected to 1 and 3.
Node 3 is connected to 1,2 and 4.
Node 4 is connected to 0,1 and 3.

``` ```
Input: V = 4, edges = [[0,3], [0,2], [2,1]]
  
Output: [[2,3], [2], [0,1], [0]]
Explanation:
Node 0 is connected to 2 and 3.
Node 1 is only connected to 2.
Node 2 is connected to 0 and 1.
Node 3 is only connected to 0.
```

## Solution

**Language:** Java  
**Runtime:** 1.44 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T05:03:22.805Z  

```java
class Solution {
    public ArrayList<ArrayList<Integer>> printGraph(int V, int edges[][]) {
        // code here
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
                for(int i=0;i<V;i++) adj.add(new ArrayList<>());
                for(int i=0;i<edges.length;i++){
                    adj.get(edges[i][0]).add(edges[i][1]);
                    adj.get(edges[i][1]).add(edges[i][0]);}
            return adj;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/print-adjacency-list-1587115620/1)