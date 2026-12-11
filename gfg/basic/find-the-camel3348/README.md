# Count Uppercase Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string  **s**, count the total number of uppercase English letters present in it.

 **Examples:** 

```
Input: s = "ckjkUUYII"
Output: 5
Explanation: The uppercase characters present in the string are 'U', 'U', 'Y', 'I', and 'I'.

```

```
Input: s = "abcd"
Output: 0
Explanation: There are no uppercase characters present in the string.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T14:16:15.093Z  

```java
class Solution {
    int countCamelCase(String s) {
        String a=s.replaceAll("[^A-Z]","");
        return a.length();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/find-the-camel3348/1)