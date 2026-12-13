# Max Product K Sized Subarray

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array  **arr[]**  and an integer  **k**. You have to find the maximum product of k contiguous elements in the array. 

 **Examples:** 

```
Input: arr[] = [1, 2, 3, 4] and k = 2
Output: 12 
Explanation: The sub-array of size 2 will be 3 4 and the product is 12.

```

```
Input: arr[] = [1, 6, 7, 8] and k = 3
Output: 336
Explanation: The sub-array of size 3 will be 6 7 8 and the product is 336.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T10:29:34.340Z  

```java
class Solution {
    public int findMaxProduct(int[] arr, int k) {
        // code here
        long pro=1;
        for(int i=0;i<k;i++){
            pro=pro*arr[i];
        }

        long max=pro;

        for(int i=k;i<arr.length;i++){
            pro=pro/arr[i-k];
            pro=pro*arr[i];

            if(pro>max) max=pro;
        }

        return (int)max;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/largest-product/1)