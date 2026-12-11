# Different Adjacent Elements

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array  **arr[]**  of integers, determine whether it is possible to rearrange the array using any number of swaps between adjacent elements - so that no two adjacent elements in the resulting array are equal.

 **Examples:** 

```
Input: arr[] = [1, 1, 2]
Output: true
Explanation: Swapping the last two elements gives [1, 2, 1], where no two adjacent elements are equal.
```

```
Input: arr[] = [7, 7, 7, 7]
Output: false
Explanation: Every element is identical, so any arrangement will always have equal adjacent elements - no sequence of swaps can fix this.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T05:06:31.812Z  

```java
class Solution {
    boolean distinctAdjacent(int[] arr) {
        int max=Integer.MIN_VALUE;
        if(arr.length==1) return true;
       HashMap<Integer,Integer> hm=new HashMap<>();
       for(int x:arr) hm.put(x,hm.getOrDefault(x,0)+1);
       for(int x:hm.keySet()) max=Math.max(max,hm.get(x));
       if(max>(arr.length+1)/2)
            return false;
        return true;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/distinct-adjacent-element2121/1)