# Closest in Sorted Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a sorted array  **arr[]**  of positive integers. The task is to find the closest value in the array to the given number  **k**. The array may contain duplicate values.

 **Note** : If the difference with k is the same for two values in the array return the greater value.

 **Examples :** 

```
Input:  arr[] = [1, 3, 6, 7], k = 4
Output: 3
Explanation: The absolute difference of 4 with each element is: |1 - 4| = 3, |3 - 4| = 1, |6 - 4| = 2, |7 - 4| = 3. The minimum difference is 1, so the closest number is 3.
```

```
Input: arr[] = [1, 2, 3, 5, 6, 8, 9], k = 4
Output: 5
Explanation: The absolute difference of 4 is 1 from both 3 and 5. Since both have the same minimum difference, return the greater value, which is 5.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T19:21:12.598Z  

```java
class Solution {
    public static int findClosest(int[] arr,int k) {
        int min=Integer.MAX_VALUE;
        int ans=0;

        for(int i=0;i<arr.length;i++){
            int diff=Math.abs(arr[i]-k);
            if(diff<min){
                min=diff;
                ans=arr[i];
            }
            else if(diff==min){
                ans=Math.max(ans,arr[i]);
            }
        }
        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/find-the-closest-number5513/1)