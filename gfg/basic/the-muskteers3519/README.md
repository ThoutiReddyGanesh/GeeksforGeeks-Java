# All 0s Together in a Binary String

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a binary string  **s**  consisting of only 0s and 1s, check if all the 0s are grouped together as a single consecutive block or not.

 **Examples:** 

```
Input: s = "000"
Output: true
Explanation: All the 0's are together.
```

```
Input: s = "111"
Output: true
Explanation: There are no 0s in the string so the condition is satisfied.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T17:32:52.143Z  

```java
class Solution {
    static boolean checkTogether(String s) {
        boolean flag = false;
        boolean end = false;

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='0'){
                if(end) return false;
                flag=true;
            }
            else if(flag){
                end=true;
            }
        }

        return true;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/the-muskteers3519/1)