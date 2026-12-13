# Distinct Sum in Array of 1 to n

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array,  **arr[]**  such that every element of the array is an integer in the range 1 to n (n is the size of arr), find the sum of all the distinct elements of the array.

 **Examples:** 

```
Input: arr[] = [5, 1, 2, 4, 6, 7, 3, 6, 7]
Output: 28
Explanation: The distinct elements in the array are [1, 2, 3, 4, 5, 6, 7]. Their sum is 1 + 2 + 3 + 4 + 5 + 6 + 7 = 28.
```

```
Input: arr[] = [1, 1, 1]
Output: 1
Explanation: The array contains only one distinct element 1.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T15:54:43.799Z  

```java
class Solution {
    public int sumOfDistinct(int[] arr) {
        // code here
        HashSet<Integer> hs=new HashSet<>();
        int sum=0;
        for(int i=0;i<arr.length;i++){
            if(hs.add(arr[i])){
                sum+=arr[i];
            }
        }
        return sum;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sum-of-distinct-elements-15115/1)