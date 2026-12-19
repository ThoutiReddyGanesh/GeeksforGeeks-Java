# Undirected Graph Cycle

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected graph with V   vertices numbered from 0   to V - 1 , represented by an adjacency list adj[][] , where adj[u] contains all vertices adjacent to vertex u, find if the graph contains a cycle.

Return true if the graph contains a cycle; otherwise, return false.

  Note: The graph may consist of multiple connected components.

 **Examples:** 

```
Input: adj[][] = [[1, 2], [0, 2], [0, 1, 3], [2]]
Output: true
Explanation: 

1 -> 2 -> 0 -> 1 is a cycle.

``` ```
Input: adj[][] = [[1], [0, 2], [1, 3], [2]]
Output: false
Explanation: 

No cycle in the graph.

```

## Solution

**Language:** Java  
**Runtime:** 0.54 s  
**Memory:** N/A  
**Submitted:** 2026-12-19T06:36:30.545Z  

```java
class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
    boolean vis[]=new boolean[adj.size()];
    Queue<int[]> q=new LinkedList<>();
    for(int j=0;j<adj.size();j++){
         if(!vis[j]){
             q.add(new int[]{j,-1});
     while(!q.isEmpty()){
         int arr[]=q.poll();
         int cur_node=arr[0];
         int parent=arr[1];
         vis[cur_node]=true;
         for(int x:adj.get(cur_node)){
             if(!vis[x]){
                 q.add(new int[]{x,cur_node});
             }
             else if(parent!=x) return true;
                }
            }
         }
     }
     return false;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1)