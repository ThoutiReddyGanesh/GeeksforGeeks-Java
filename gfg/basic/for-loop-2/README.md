# Even Positioned Characters in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string  **s**, return a string containing all characters present at even indices (0, 2, 4,...). The characters must appear in the same order as in the original string.

 **Examples:** 

```
Input: s = "Geeks"
Output: Ges
Explanation: The characters at even indices 0, 2 and 4 are G, e and s, respectively.
```

```
Input: s = "DoctorPhenomenal"
Output: DcoPeoea
Explanation: The characters at even indices are collected in their original order.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T05:19:50.998Z  

```java
class Solution {
    public String getEvenCharacters(String s) {
        // code here
        String ans="";
        for(int i=0;i<s.length();i+=2)
            ans+=s.charAt(i);
        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/for-loop-2/1)