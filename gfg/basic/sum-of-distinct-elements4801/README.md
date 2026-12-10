# Sum of Distinct in Array

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

You are given an array  **a**  **rr**. Find the sum of distinct elements in an array.

 **Examples:** 

```
Input: arr[] = [1, 2, 3, 4, 5]
Output: 15
Explanation: Distinct elements are 1, 2, 3, 4, 5. So sum is 15.
```

```
Input: arr[] = [5, 5, 5, 5, 5]
Output: 5
Explanation: Only Distinct element is 5. So sum is 5.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T16:26:17.182Z  

```java
class Solution {
    int findSum(int[] arr) {
        // code here
        HashSet<Integer> hs=new HashSet<>();
        int sum=0;
        for(int x:arr){
            hs.add(x);
        }
        for(int x:hs){
           sum+=x;
        }
        return sum;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sum-of-distinct-elements4801/1)