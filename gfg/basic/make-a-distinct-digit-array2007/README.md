# Make Distinct Digit Array

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array  **arr[]**  of non-negative integers, find all distinct digits present in the array elements. Return the digits in ascending order.

 **Examples :** 

```
Input: arr[] = [131, 11, 48]
Output: [1, 3, 4, 8]
Explanation: 1, 3, 4, and 8 are only distinct digits that can be extracted from the numbers of the array.

```

```
Input: arr[] = [111, 222, 333, 4444, 666]
Output: [1, 2, 3, 4, 6]
Explanation: 1, 2, 3, 4, and 6 are only distinct digits that can be extracted from the numbers of the array.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T17:12:44.446Z  

```java
class Solution {
    public ArrayList<Integer> distDigit(int[] arr) {
        HashSet<Integer> hs=new HashSet<>();
        ArrayList<Integer> al=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            int temp=arr[i];
            if(temp==0) hs.add(0);
            while(temp!=0){
                int rem=temp%10;
                hs.add(rem);
                temp=temp/10;
            }
        }
        al.addAll(hs);
        Collections.sort(al);
        return al;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/make-a-distinct-digit-array2007/1)