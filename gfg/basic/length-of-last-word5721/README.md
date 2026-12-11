# Length of the Last Word

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string  **s**  consisting of upper-case and lower-case alphabets along with space characters ' ', return the length of the last word present in the string.

Note: The string may contain trailing spaces.

**Examples :
**

```
Input: s = "Geeks for Geeks"
Output: 5
Explanation: The last word is "Geeks" of length 5.
```

```
Input: s = "Start Coding Here "
Output: 4
Explanation: The last word is "Here" of length 4.
```

 **Constraints:** 
1 ≤ |s| ≤ 100
|s| denotes the length of the string s.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T17:53:12.296Z  

```java
class Solution {
    public int lastWordLen(String s) {
        // code here
         String a[]=s.split(" ");
         String b=a[a.length-1];
        return b.length();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/length-of-last-word5721/1)