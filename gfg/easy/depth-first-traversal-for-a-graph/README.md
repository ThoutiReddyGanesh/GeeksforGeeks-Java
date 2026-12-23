# DFS of Graph

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a connected undirected graph containing **V** vertices represented by a 2-d adjacency list **adj[][]**, where each adj[i] represents the list of vertices connected to vertex i. Perform a Depth First Search (DFS) traversal starting from vertex 0, visiting vertices from left to right as per the given adjacency list, and return a list containing the DFS traversal of the graph. **Note** : Do traverse in the same order as they are in the given adjacency list.

 **Examples:** 

```
Input: adj[][] = [[2, 3, 1], [0], [0, 4], [0], [2]]

Output: [0, 2, 4, 3, 1]
Explanation: Starting from 0, the DFS traversal proceeds as follows:
Visit 0 → Output: 0 
Visit 2 (the first neighbor of 0) → Output: 0, 2 
Visit 4 (the first neighbor of 2) → Output: 0, 2, 4 
Backtrack to 2, then backtrack to 0, and visit 3 → Output: 0, 2, 4, 3 
Finally, backtrack to 0 and visit 1 → Final Output: 0, 2, 4, 3, 1
``` ```
Input: adj[][] = [[1, 2], [0, 2], [0, 1, 3, 4], [2], [2]]

Output: [0, 1, 2, 3, 4]
Explanation: Starting from 0, the DFS traversal proceeds as follows: 
Visit 0 → Output: 0 
Visit 1 (the first neighbor of 0) → Output: 0, 1 
Visit 2 (the first neighbor of 1) → Output: 0, 1, 2 
Visit 3 (the first neighbor of 2) → Output: 0, 1, 2, 3 
Backtrack to 2 and visit 4 → Final Output: 0, 1, 2, 3, 4
```

## Solution

**Language:** Java  
**Runtime:** 0.24 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T04:37:16.707Z  

```java
class Solution {
    void dfs(ArrayList<ArrayList<Integer>> adj,ArrayList<Integer> al,int[] vis,int st){
        if(vis[st]==1) return;
        vis[st]=1;
        al.add(st);
        for(int i=0;i<adj.get(st).size();i++){
            int v=adj.get(st).get(i);
            if(vis[v]==0){
                dfs(adj,al,vis,v);
            }
        }
    }
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj){
        ArrayList<Integer> al=new ArrayList<>();
        int[] vis=new int[adj.size()];
        dfs(adj,al,vis,0);
        return al;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/depth-first-traversal-for-a-graph/1)