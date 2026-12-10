# Max Triplet Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array  **arr**, the task is to find the maximum triplet sum in the array.

 **Examples:** 

```
Input : arr[] = [4, 2, 7, 9]
Output : 20
Explanation: Max triplet sum is 4 + 7 + 9 = 20
```

```
Input : arr[] = [1, 0, 8, 6, 4, 2] 
Output : 18 
Explanation: Max triplet sum is 8 + 6 + 4 = 18
```

```
Input : arr[] = [2, 2, 1, 1] 
Output : 5
Explanation: Max triplet sum is 2 + 2 + 1 = 5
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T17:47:54.707Z  

```java
class Solution {
    public int maxTripletSum(List<Integer> arr) {
        Collections.sort(arr);
        return arr.get(arr.size()-1)+arr.get(arr.size()-2)+arr.get(arr.size()-3);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximum-triplet-sum-in-array0129/1)