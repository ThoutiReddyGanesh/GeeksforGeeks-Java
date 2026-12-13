# Rearrange Array for Alternate Increase

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a 0-indexed array  **arr[]**  of positive integers, check if its elements can be rearranged such that every element at an odd index is strictly greater than the element at the previous even index.

In other words, the rearranged array must satisfy arr[i] > arr[i-1] for every odd index i.

 **Examples:** 

```
Input: arr[] = [5, 4, 3, 2, 1]
Output: true
Explanation: Rearranging to [4, 5, 2, 3, 1] is valid because the elements at odd indices are strictly greater than the preceding even indices (5 > 4 and 3 > 2).
```

```
Input: arr[] = [4, 1, 1, 1]
Output: false
Explanation: The value 1 appears three times, which is more than half of the elements.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T14:52:55.127Z  

```java
class Solution {
    public boolean formatArray(int[] arr) {
        // code here

        Arrays.sort(arr);
        int n=arr.length;

        for(int i=0;i<n/2;i++){
            if(arr[i]==arr[i+n/2]){
                return false;
            }
        }
        return true;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/play-with-an-array/1)