# Remove Repeated Digits

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a number n, remove consecutive repeated digits from it.

 **Examples:** 

```
Input: n = 1224
Output: 124
Explanation: Two consecutive occurrences of 2 have been reduced to one.

```

```
Input: n = 1242
Output: 1242
Explanation: No digit is repeating consecutively in n.

```

 **Constraints:** 
1<=n<=1018

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T17:44:30.448Z  

```java
class Solution {
    public long modify(long N) {
        // code here
        char[] arr=String.valueOf(N).toCharArray();
        String ans="";
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]!=arr[i+1])
                ans+=arr[i];
        }
        ans+=arr[arr.length-1];
     return Long.parseLong(ans);
    }
}    

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/remove-repeated-digits-in-a-given-number4014/1)