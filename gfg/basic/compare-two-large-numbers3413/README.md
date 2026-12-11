# Compare two Large Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given two non-negative integers  **a**  and  **b**  represented as strings, compare them.

- Return 1 if a < b 
- Return 2 if a > b
- Return 3 if a = b.

 **Note:** The strings may contain leading zeros.

 **Examples:** 

```
Input: a = "1234", b = "12345"
Output: 1
Explanation: 1234 is less than 12345, so return 1.
```

```
Input: a = "100", b = "000000100"
Output: 3
Explanation: After ignoring leading zeros, both represent 100, so return 3.
```

**Constraints:
**1<=a.size(), b.size()<=155
Both string a and b contains character '0' to '9'

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T17:07:29.266Z  

```java
class Solution {
    int check(String a, String b) {
        String x = a.replaceFirst("^0+(?!$)", "");
        String y = b.replaceFirst("^0+(?!$)", "");

        if(x.length()<y.length()) return 1;
        else if(x.length()>y.length()) return 2;
        else if(x.compareTo(y)<0) return 1;
        else if(x.compareTo(y)>0) return 2;

        return 3;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/compare-two-large-numbers3413/1)