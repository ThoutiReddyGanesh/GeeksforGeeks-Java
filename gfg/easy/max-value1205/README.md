# Max value

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

In a given array  **arr[],**  find the maximum value of  **(arr[i] – i) - (arr[j] – j)**  where  **i**  is not equal to  **j** and  **n**  is the size of the array.  **i**  and  **j**  vary from  **0**  to  **n-1**    **arr[]**.

 **Examples:** 

```
Input: arr[] = [9, 15, 4, 12, 13]
Output: 12
Explanation: (a[1]-1) - (a[2]-2) = (15-1)-(4-2) = 12
```

```
Input: arr[] = [3, 1, 2, 4]
Output: 3
Explanation: (a[0]-0) -(a[1]-1) = (3-0) - (1-1) = 3

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T15:53:47.192Z  

```java
class Solution {
    public int maxVal(List<Integer> arr) {
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;

        for(int i=0;i<arr.size();i++){
            int val=arr.get(i)-i;
            max=Math.max(max,val);
            min=Math.min(min,val);
        }
        return max-min;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/max-value1205/1)