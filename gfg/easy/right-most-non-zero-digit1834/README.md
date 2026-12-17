# Rightmost Non-Zero Digit

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]** of size **n** containing non-negative integers, return the rightmost non-zero digit in the product of all array elements.

If there is no rightmost non-zero digit, return -1.

 **Examples:** 

```
Input: arr[] = [3, 23, 30, 45]
Output: 5
Explanation: Product of these numbers are 93150, rightmost non-zero digit is 5.
``` ```
Input: arr[] = [1, 2, 3, 4, 5]
Output: 2
Explanation: Product of these numbers are 120, rightmost non-zero digit is 2.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-17T03:07:13.814Z  

```java
class Solution {
    public int rightmostNonZeroDigit(int[] arr) {
        // code here
        long p=1;

        for(int i=0;i<arr.length;i++){
            p=p*arr[i];
        }

        while(p>0){
            int d=(int)(p%10);
            if(d!=0) return d;
            p=p/10;
        }

        return -1;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/right-most-non-zero-digit1834/1)