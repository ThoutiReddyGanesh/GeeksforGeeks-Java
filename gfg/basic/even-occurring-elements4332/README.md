# Even Occurring Elements

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array arr[] of integers, find and return the elements with even occurrences in the array. If no such element exists, return -1. Elements should be returned in order of occurrence.

 **Examples** :

```
Input: arr[] = [9, 12, 23, 10, 12, 12, 15, 23, 14, 12, 15]
Output: [12, 15, 23]
Explanation: The numbers 12, 15, and 23 each appear an even number of times.
```

```
Input: arr[] = [23, 12, 56, 34, 32]
Output: [-1]
Explanation: Every number in the array occurs an odd number of times.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T18:43:23.924Z  

```java
import java.util.*;

class Solution {
    public ArrayList<Integer> findEvenOccurrences(int[] arr) {
        LinkedHashMap<Integer,Integer> hm=new LinkedHashMap<>();
        ArrayList<Integer> al=new ArrayList<>();
        for(int x:arr)hm.put(x,hm.getOrDefault(x,0)+1);
        for(int x:hm.keySet()){
            if(hm.get(x)%2==0)al.add(x);
        }
        if(al.size()==0)al.add(-1);
        return al;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/even-occurring-elements4332/1)