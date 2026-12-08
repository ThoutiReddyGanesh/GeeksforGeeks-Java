# Overlapping Intervals

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of intervals  **arr[][]**, where  **arr[i]**  =  **[starti, endi]** i.e., starti ≤ endi, represents the start and end points of the ith interval, merge all overlapping intervals and return the resulting array of non-overlapping intervals.
 **Note:** Two intervals [a, b] and [c, d] such that a ≤ c, are considered overlapping if  c ≤ b.

 **Examples:** 

```
Input: arr[][] = [[1, 3], [2, 4], [6, 8], [9, 10]]
Output: [[1, 4], [6, 8], [9, 10]]
Explanation: In the given intervals we have only two overlapping intervals here, [1, 3] and [2, 4] which on merging will become [1, 4]. Therefore we will return [[1, 4], [6, 8], [9, 10]].

```

```
Input: arr[][] = [[6, 8], [1, 9], [2, 4], [4, 7]]
Output: [[1, 9]]
Explanation: In the given intervals all the intervals overlap with the interval [1, 9]. Therefore we will return [1, 9].

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T09:27:37.716Z  

```java
class Solution {
    public ArrayList<ArrayList<Integer>> mergeOverlap(int[][] arr) {
        // Code here
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        Arrays.sort(arr,(a,b)->Integer.compare(a[0],b[0]));
        int start=arr[0][0];
        int end=arr[0][1];
        for(int i=1;i<arr.length;i++){
            int st=arr[i][0];
            int en=arr[i][1];
            if(st<=end){
                if(en>=end) end=en;
            }
            else{
                ArrayList<Integer> al=new ArrayList<>();
                al.add(start);
                al.add(end);
                ans.add(al);
                start=st;
                end=en;
            }
        }
        ArrayList<Integer> al=new ArrayList<>();
        al.add(start);
        al.add(end);
        ans.add(al);
    return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/overlapping-intervals--170633/1)