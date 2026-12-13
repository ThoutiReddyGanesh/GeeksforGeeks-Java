# Same Frequency in Two Halves

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string  **s**, split it into two halves from the middle. If the length of s is odd, ignore the middle character before splitting.

 **Examples:** 

```
Input: s = "abcdbca"
Output: true
Explanation: The string has length 7 which is odd, hence we ignore the middle character 'd'. The frequency of 'a', 'b' and 'c' is same in both the halves.
```

```
Input: s = "abbaab"
Output: false
Explanation: The first half "abb" and the second half "aab" do not have the same character frequencies.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T12:40:19.808Z  

```java
class Solution {
    public boolean halvesMatch(String s) {
        // code here
        int n=s.length();
        int a[]=new int[26];
        int b[]=new int[26];

        for(int i=0;i<n/2;i++){
            a[s.charAt(i)-'a']++;
        }

        for(int i=(n+1)/2;i<n;i++){
            b[s.charAt(i)-'a']++;
        }

        for(int i=0;i<26;i++){
            if(a[i]!=b[i]) return false;
        }

        return true;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/riyas-test1450/1)