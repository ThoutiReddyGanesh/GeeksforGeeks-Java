# Max Odd Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array  **arr[]**  of integers, determine whether a subsequence exists with an odd sum. If such a subsequence exists, return the maximum possible odd sum. If no subsequence with an odd sum can be formed, return -1.

 **Examples:** 

```
Input: arr = [4, -3, 3, -5]
Output: 7
Explanation: The subsequence with the maximum odd sum is [4, 3], and the sum is 4 + 3 = 7.
```

```
Input: arr = [2, 5, -4, 3, -1]
Output: 9
Explanation: The subsequence with the maximum odd sum is [2, 5, 3, -1], and the sum is 2 + 5 + 3 + (-1) = 9.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T10:41:34.579Z  

```java
class Solution {
    public int findMaxOddSum(int[] arr) {
            int sum=0,min=Integer.MAX_VALUE,max=Integer.MIN_VALUE;
            for(int x:arr){
                if(x>0) sum+=x;
                if(x%2!=0){
                    if(x>0) min=Math.min(min,x);
                    else max=Math.max(max,x);
                }
            }
            if(sum%2!=0) return sum;
            if(min==Integer.MAX_VALUE && max==Integer.MIN_VALUE) return -1;
            if(min==Integer.MAX_VALUE) return sum+max;
            if(max==Integer.MIN_VALUE) return sum-min;
            return Math.max(sum-min,sum+max);
        }
    }
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/max-odd-sum0651/1)