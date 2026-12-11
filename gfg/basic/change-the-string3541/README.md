# Change the Case based on First Character

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string  **s**, the task is to change the complete string to uppercase or lowercase depending on the case of the first character.

 **Examples:** 

```
Input: s = "abCD"
Output: "abcd"
Explanation: The first letter (a) is lowercase. Hence, the complete string is made lowercase.

```

```
Input: s = "Abcd"
Output: "ABCD"
Explanation: The first letter (A) is uppercase. Hence, the complete string is made uppercase.
```

 **Constraints:** 
1<=|s|<=104

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T13:41:36.002Z  

```java
class Solution {
    String modify(String s) {
      char a=s.charAt(0);
    char b=Character.toLowerCase(a);
        if(s.charAt(0)==b) return s.toLowerCase();
         return s.toUpperCase();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/change-the-string3541/1)