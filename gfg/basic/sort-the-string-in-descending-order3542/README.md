# Sort String in Descending Order

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string  **s** containing only lowercase alphabets, the task is to sort it in lexicographically descending order.

 **Examples:** 

```
Input: s = "geeks"
Output: "skgee"
Explanation: It's the lexicographically descending order.

```

```
Input: s = "for"
Output: "rof"
Explanation: "rof" is in lexicographically-descending order.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T14:36:31.887Z  

```java
class Solution {
    public String reverseSort(String s) {
        char[] ans=s.toCharArray();
        Arrays.sort(ans);

        return new StringBuilder(new String(ans)).reverse().toString();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sort-the-string-in-descending-order3542/1)