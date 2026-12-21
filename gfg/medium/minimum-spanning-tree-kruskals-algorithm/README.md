# Kruskal's Algorithm

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a weighted, undirected, and connected graph with V vertices and edges are represented as an edge list edges[][], where edges[i] = [u, v, w] denotes an undirected edge between u and v with weight w. Find the sum of the weights of the edges in the Minimum Spanning Tree (MST) of the graph using Kruskal's Algorithm.

```
Input: V = 3, edges[][] = [[0, 1, 5], [1, 2, 3], [0, 2, 1]]

Output: 4
Explanation:

The Spanning Tree resulting in a weight of 4 is shown above.
``` ```
Input: V = 2, edges = [[0, 1, 5]]
  
Output: 5 
Explanation: Only one Spanning Tree is possible which has a weight of 5.

```

## Solution

**Language:** Java  
**Runtime:** 0.31 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T04:25:31.205Z  

```java
class Solution {
    static int parent[];
    static int find(int x){
        if(x!=parent[x]){
        parent[x]=find(parent[x]);}
        return parent[x];
    }
    static boolean union(int x,int y){
        int rootx=find(x);
        int rooty=find(y);
        if(rootx!=rooty) {
            parent[rootx]=rooty; return true;
        }
        return false;
        
    }
    static int kruskalsMST(int v, int[][] edges) {
        // code here
        parent=new int[v];
        for(int i=0;i<v;i++) parent[i]=i;
        int minwt=0;
        int c=0;
        Arrays.sort(edges,(a,b)->(a[2]-b[2]));
        for(int arr[]:edges){
            int x=arr[0];
            int y=arr[1];
            int w=arr[2];
        if(union(x,y)){
            minwt+=w;
            c++;
        }
        if(c==v-1) return minwt;
    }
        return minwt;
    }
}


```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-spanning-tree-kruskals-algorithm/1)