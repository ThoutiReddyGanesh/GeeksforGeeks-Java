# Half Ascending and Half Descending Sort

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array  **arr[]** of even size, sort the first half of the array in ascending order and the second half in descending order.

 **Examples:** 

```
Input: arr[] = [10, 20, 30, 40]
Output: [10, 20, 40, 30]
Explanation: 
The array is divided into two equal halves: [10, 20] and [30, 40].
The first half is already in ascending order, so it remains [10, 20].
The second half is sorted in descending order, changing [30, 40] to [40, 30].
Thus, the final array becomes [10, 20, 40, 30].

```

```
Input: arr[] = [5, 4, 6, 2, 3, 8, 9, 7]
Output: [2, 4, 5, 6, 9, 8, 7, 3] 
Explanation: 
The array is divided into two equal halves: [5, 4, 6, 2] and [3, 8, 9, 7].
Sorting the first half in ascending order gives [2, 4, 5, 6].
Sorting the second half in descending order gives [9, 8, 7, 3].
Combining both halves, the final array becomes [2, 4, 5, 6, 9, 8, 7, 3].

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T17:42:11.223Z  

```java
class Solution {
    public ArrayList<Integer> customSort(int[] arr) {
        // code here
        ArrayList<Integer> al=new ArrayList<>();
         ArrayList<Integer> ans=new ArrayList<>();
            ArrayList<Integer> bl=new ArrayList<>();
        for(int i=0;i<arr.length/2;i++) {
            al.add(arr[i]);
    }
            for(int i=arr.length/2;i<arr.length;i++) {
               ans.add(arr[i]);
    }
    Collections.sort(al);
   Collections.sort(ans, Collections.reverseOrder());
    bl.addAll(al);
    bl.addAll(ans);
    return bl;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sort-first-half-in-ascending-and-second-half-in-descending1714/1)