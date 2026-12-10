# Min Sum Conditional Pair From Two Arrays

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given two arrays  **a[]**  and  **b[]**  of the same size, find the minimum sum of two elements such that one element is from a[] and the other is from b[], and they are not at the same index in their respective arrays.

 **Examples** :

```
Input: a[] = [5, 4, 13, 2, 1], b[] = [2, 3, 4, 6, 5]
Output: 3
Explanation: The minimum sum is obtained by taking 1 from a[] and 2 from b[]. The sum is 1 + 2 = 3.
```

```
Input: a[] = [5, 4, 13, 1], b[] = [3, 2, 6, 1]
Output: 3
Explanation: The minimum sum is obtained by taking 1 from a[] and 2 from b[]. We can't take 1 from b[] as it is at the same index.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T18:02:03.557Z  

```java
class Solution{
    public int minSum(int[] a,int[] b){
        int min=Integer.MAX_VALUE;
        int secondMin=Integer.MAX_VALUE;
        int idx=0;
        int mix=Integer.MAX_VALUE;
        int secondMix=Integer.MAX_VALUE;
        int box=0;
        for(int i=0;i<a.length;i++){
            if(a[i]<min){
                secondMin=min;
                min=a[i];
                idx=i;
            }
            else if(a[i]<secondMin){
                secondMin=a[i];
            }
        }
        for(int j=0;j<b.length;j++){
            if(b[j]<mix){
                secondMix=mix;
                mix=b[j];
                box=j;
            }
            else if(b[j]<secondMix){
                secondMix=b[j];
            }
        }
        if(idx!=box)return min+mix;
        return Math.min(min+secondMix,secondMin+mix);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-sum-of-two-elements-from-two-arrays0253/1)