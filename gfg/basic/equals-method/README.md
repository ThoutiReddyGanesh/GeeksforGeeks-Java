# Check Identical Arrays

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a two integer arrays  **a[]** and  **b[]**, return true if both the arrays contain the same elements in the same order. Otherwise, return false. 

 **Examples:** 

```
Input: a[] = [1, 2, 3, 4], b[] = [4, 3, 2, 1]
Output: false
Explanation: Both arrays are not same as they don't contain elements in the same order. So we print false.
```

```
Input: a[] = [5, 6, 7, 8, 9], b[] = [5, 6, 7, 8, 9]
Output: true
Explanation: Both arrays are same as they contain the same elements and in same order. So we print true.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T18:52:26.150Z  

```java
class Solution {
    public boolean checkIdentical(int a[], int b[]) {
        // code here
        if(a.length!=b.length) return false;
        int i=0;
        int j=0;
        while(i<a.length){
            if(a[i]!=b[j]) return false;
            i++;j++;
        }
    return true;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/equals-method/1)