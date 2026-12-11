# Check Palindrome Ignoring Case

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string  **s** consisting only of English alphabets, check whether it is a palindrome or not, ignoring the case of the letters. A string is a palindrome if it reads the same forward and backward when case differences are ignored.

Return true if s is a palindrome, otherwise return false.

 **Examples:** 

```
Input: s = "Hello"
Output: false
Explanation: Hello is not equal to olleH so it's not a palindrome.
```

```
Input: s = "TenEt"
Output: true
Explanation: TenEt == tEneT as we are ignoring the case.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T12:59:26.074Z  

```java
class Solution {
    public boolean isPalindrome(String a) {
        // code here
        String s=a.toLowerCase();
        StringBuilder sb=new StringBuilder(s);
        if(s.equals(sb.reverse().toString())) return true;
    return false;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/check-palindrome--141628/1)