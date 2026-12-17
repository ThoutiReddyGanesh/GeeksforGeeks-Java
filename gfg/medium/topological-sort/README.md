# Topological Sort

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a Directed Acyclic Graph (DAG) with **V** vertices numbered from 0 to V - 1, represented by an adjacency list **adj[][]**, return a topological ordering of its vertices.

A topological ordering is a linear ordering of vertices such that for every directed edge u -> v, vertex u appears before vertex v in the ordering.

 **Note:** Multiple valid topological orderings may exist. Any valid ordering is accepted. The output is true if the returned ordering is valid; otherwise, it is false.

 **Examples:** 

```
Input: adj[][] = [[], [0], [0], [0]]

Output: true
Explanation: The output true denotes that the order is valid. Few valid Topological orders for the given graph are:
[3, 2, 1, 0]
[1, 2, 3, 0]
[2, 3, 1, 0]
``` ```
Input: adj[][] = [[], [3], [3], [], [1, 0], [0, 2]]

Output: true
Explanation: The output true denotes that the order is valid. Few valid Topological orders for the graph are:
[4, 5, 0, 1, 2, 3]
[5, 2, 4, 0, 1, 3]
```

## Solution

**Language:** Java  
**Runtime:** 0.39 s  
**Memory:** N/A  
**Submitted:** 2026-12-17T09:52:08.402Z  

```java
class Solution {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        int indegree[]=new int[adj.size()];
      for(int i=0;i<adj.size();i++){
          for(int j=0;j<adj.get(i).size();j++){
              int v=adj.get(i).get(j);
              indegree[v]++; 
            }
        }
            Queue<Integer> q=new LinkedList<>();
            for(int i=0;i<adj.size();i++){
                if(indegree[i]==0) q.add(i);
            }
            
        ArrayList<Integer> al=new ArrayList<>();
        while(!q.isEmpty()){
            int cur=q.poll();
            al.add(cur);
            for(int i=0;i<adj.get(cur).size();i++){
                int a=adj.get(cur).get(i);
                 indegree[a]--;
                if(indegree[a]==0){
                    q.add(a);
            }
        }
        }
    return al;
    
    }
}
          
     
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/topological-sort/1)