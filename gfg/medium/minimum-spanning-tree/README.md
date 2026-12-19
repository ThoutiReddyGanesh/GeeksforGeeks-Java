# Minimum Spanning Tree

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected, weighted, and connected graph represented by an adjacency list **adj[][][]**, where adj[u] contains pairs [v, w] representing an edge between vertices **u** and **v** with weight **w**.

A Minimum Spanning Tree (MST) is a subset of edges that connects all vertices of the graph without forming any cycle and has the minimum possible total edge weight.

Find the total weight of the Minimum Spanning Tree (MST) using Prim's Algorithm.

 **Examples:** 

```
Input: adj[][][] = [[[1, 5], [2, 1]], [[0, 5], [2, 3]], [[0, 1], [1, 3]]]
 
Output: 4
Explanation:

The MST contains edges (0, 2) with weight 1 and (1, 2) with weight 3. The total weight is 1 + 3 = 4.
``` ```
Input: adj[][][] = [[[1, 5]], [[0, 5]]]

 

Output: 5 
Explanation: Only one Spanning Tree is possible which has a weight of 5.
```

## Solution

**Language:** Java  
**Runtime:** 0.2 s  
**Memory:** N/A  
**Submitted:** 2026-12-19T05:32:38.013Z  

```java
class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        int ans=0;
        boolean vis[]=new boolean[adj.size()];
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->(a[1]-b[1]));
        pq.add(new int[]{0,0});
        while(!pq.isEmpty()){
            int arr[]=pq.poll();
            int cur_node=arr[0];
            int cur_dis=arr[1];
            if(vis[cur_node]) continue;
            vis[cur_node]=true;
            ans+=cur_dis;
            for(ArrayList<Integer> al:adj.get(cur_node)){
                int adj_node=al.get(0);
                int adj_dis=al.get(1);
                if(!vis[adj_node])
                   pq.add(new int[]{adj_node,adj_dis});
            }
        }
    return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-spanning-tree/1)