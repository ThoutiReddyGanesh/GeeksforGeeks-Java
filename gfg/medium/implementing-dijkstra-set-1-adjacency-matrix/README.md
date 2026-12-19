# Dijkstra Algorithm

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a connected, weighted, undirected graph with **V** vertices and no negative edge weights, represented by an adjacency list **adj[][][]**, and a source vertex src, calculate the shortest distance from **src** to every vertex in the graph.

Each adj[u] contains pairs [v, wt], where v is an adjacent vertex and wt is the weight of the edge connecting vertices u and v.

Return an array of integers where the ith element represents the shortest distance from the source vertex src to vertex i.

 **Note:** It is guaranteed that all the shortest distance will fit in a 32-bit integer.

 **Examples:** 

```
Input: adj[][][] = [[[1, 1], [2, 6]], [[0, 1], [2, 3]], [[0, 6], [1, 3]]], src = 2
Output: [4, 3, 0]
Explanation:

Shortest Paths:
For 2 to 0 minimum distance will be 4. By following path 2 -> 1 -> 0
For 2 to 1 minimum distance will be 3. By following path 2 -> 1
For 2 to 2 minimum distance will be 0. By following path 2 -> 2

``` ```
Input: adj[][][] = [[[1, 4], [2, 8]], [[0, 4], [4, 6]], [[0, 8], [3, 2]], [[2, 2], [4, 10]], [[1, 6], [3, 10]]], src = 0
Output: [0, 4, 8, 10, 10]
Explanation: 

Shortest Paths: 
For 0 to 1 minimum distance will be 4. By following path 0 -> 1
For 0 to 2 minimum distance will be 8. By following path 0 -> 2
For 0 to 3 minimum distance will be 10. By following path 0 -> 2 -> 3 
For 0 to 4 minimum distance will be 10. By following path 0 -> 1 -> 4
```

## Solution

**Language:** Java  
**Runtime:** 1.89 s  
**Memory:** N/A  
**Submitted:** 2026-12-19T05:07:44.183Z  

```java
class Solution {
    public ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                       int src) {
        // code here
        ArrayList<Integer> dis=new ArrayList<>();
        
        for(int i=0;i<adj.size();i++) {
            dis.add(Integer.MAX_VALUE);
        }
        dis.set(src,0);
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->(a[1]-b[1]));
        pq.add(new int[]{src,0});
        while(!pq.isEmpty()){
            int arr[]=pq.poll();
            int cur_node=arr[0];
            int cur_dis=arr[1];
            if(cur_dis>dis.get(cur_node)) continue;
            for(ArrayList<Integer> al:adj.get(cur_node)){
                int adj_node=al.get(0);
                int adj_dis=al.get(1);
                if(cur_dis+adj_dis<dis.get(adj_node)){
                   dis.set(adj_node,cur_dis+adj_dis);
                   pq.add(new int[]{adj_node,cur_dis+adj_dis});
            }
        }
    }
    return dis;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/implementing-dijkstra-set-1-adjacency-matrix/1)