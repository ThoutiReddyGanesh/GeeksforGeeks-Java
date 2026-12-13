# Floor and Ceil in Unsorted

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an unsorted array  **arr[]**  of integers and an integer  **x**, find the floor and ceiling of  **x**  in  **arr[]**.

- Floor of x is the largest element which is smaller than or equal to x. Floor of x doesn’t exist if x is smaller than smallest element of arr[].
- Ceil of x is the smallest element which is greater than or equal to x. Ceil of x doesn’t exist if x is greater than greatest element of arr[].

Return an array of integers denoting the `[floor, ceil]`. Return `-1` for floor or ceiling if the floor or ceiling is not present.

 **Examples:** 

```
Input: x = 7, arr[] = [5, 6, 8, 9, 6, 5, 5, 6]
Output: 6, 8
Explanation: Floor of 7 is 6 and ceil of 7 is 8.

```

```
Input: x = 10, arr[] = [5, 6, 8, 8, 6, 5, 5, 6]
Output: 8, -1
Explanation: Floor of 10 is 8 but ceil of 10 is not possible.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T13:51:18.527Z  

```java
class Solution {
    public int[] getFloorAndCeil(int x, int[] arr) {
        // code here
        int f=-1,c=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<=x && arr[i]>f) f=arr[i];
            if(arr[i]>=x && (c==-1 || arr[i]<c)) c=arr[i];
        }
        return new int[]{f,c};
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/ceil-the-floor2802/1)