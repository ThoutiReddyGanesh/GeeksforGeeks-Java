# Duck Number

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string  **s**  representing a positive number, find if it is a Duck number.

A number is called a Duck number if:

- It does not start with 0.
- It contains at least one 0 after the first digit.

The number is given as a string because leading zeroes must be preserved and checked.

 **Examples:** 

```
Input: s = "707069"
Output: true
Explanation: The number does not start with 0 and contains 0 at a non-leading position.
```

```
Input: s = "02364"
Output: false
Explanation: The number starts with 0, so it is not a Duck number.

```

```
Input: s = "12030"
Output: true
Explanation: The number does not start with 0 and contains 0 at non-leading positions.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T14:48:09.074Z  

```java
class Solution {
    public boolean checkDuck(String s) {
        // code here
      char []ans=s.toCharArray();
              int c=0;
              if(ans[0]=='0') return false;
              for(int i=1;i<ans.length;i++){
                  if(ans[i]=='0')c++;
                  if(c>=1) return true;
                  
              }
            return false;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/zero-number2158/1)