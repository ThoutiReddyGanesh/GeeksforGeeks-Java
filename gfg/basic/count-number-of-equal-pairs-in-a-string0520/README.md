# Count Equal Pairs in String

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string  **s**, count the number of pairs of indices [i, j] such that s[i] is equal to s[j]. Note that [i, j] and [j, i] are counted as different pairs, and pairs where i == j are also valid and counted.

 **Note:**  s contains only lowercase English characters.

 **Examples:** 

```
Input: s = "air"
Output: 3
Explanation: The only equal pairs are [0, 0], [1, 1], and [2, 2], since all characters are distinct.
```

```
Input: s = "aa"
Output: 4
Explanation: The equal pairs are [0, 0], [0, 1], [1, 0], and [1, 1].

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T13:56:38.013Z  

```java
class Solution {
    public int equalPairs(String s) {
        int a[]=new int[26];

        for(int i=0;i<s.length();i++){
            a[s.charAt(i)-'a']++;
        }

        int c=0;
        for(int i=0;i<26;i++){
            c+=a[i]*a[i];
        }

        return c;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-number-of-equal-pairs-in-a-string0520/1)