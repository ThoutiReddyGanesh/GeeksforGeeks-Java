# Missing in Another Shuffled Array

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array  **arr1**. The contents of arr are copied into another array  **arr2**  and numbers are shuffled. Also, one element is removed from arr2. The task is to find the missing element.

 **Examples:** 

```
Input: arr1[] = [4, 8, 1, 3, 7] and arr2[] = [7, 4, 3, 1]
Output: 8
Explanation: 8 is the only element missing from arr2.

```

```
Input: arr1[] = [12, 10, 15, 23, 11, 30] and arr2[] = [15, 12, 23, 11, 30]
Output: 10
Explanation: 10 is the only element missing from arr2.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T18:06:32.749Z  

```java
class Solution {
    public int findMissing(int[] arr1,int[] arr2) {
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        int i=0;
        int j=0;
        while(i<arr1.length && j<arr2.length){
            if(arr1[i]!=arr2[j])return arr1[i];
            i++;
            j++;
        }
        return arr1[arr1.length-1];
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/missing-number-in-shuffled-array0938/1)