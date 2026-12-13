# Shortest Unsorted Subarray

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array  **arr** of distinct numbers. Find the length of the shortest unordered (neither increasing nor decreasing) subarray in the given array. If there is no subarray then return 0.

 **Examples:** 

```
Input: arr[] = [7, 9, 10, 8, 11]
Output: 3
Explanation: Shortest unsorted subarray is 9, 10, 8 which is of 3 elements.
```

```
Input: arr[] = [1, 2, 3, 5]
Output: 0
Explanation: There is no unsorted subarray.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T10:46:48.515Z  

```java
class Solution {
    public int shortestUnorderedSubarray(int arr[]) {
        // Code Here
        for(int i=1;i<arr.length-1;i++){
            if((arr[i]>arr[i-1] && arr[i]>arr[i+1]) ||
               (arr[i]<arr[i-1] && arr[i]<arr[i+1]))
                return 3;
        }
        return 0;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/shortest-un-ordered-subarray3634/1)