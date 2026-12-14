# Check for 0 Between 1's in Binary String

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a binary string  **s**  consisting of '0' and '1', determine whether it is valid such that no '0' appears between two '1's.

Return  **true**  if valid, otherwise return  **false**.

 **Examples:** 

```
Input: s = "100"
Output: true
Explanation: The string contains only one '1', so no `'0' appears between two '1's', hence it is valid.

```

```
Input: s = "1110001"
Output: false
Explanation: The string has '0' occurring between '1's, so it is not valid.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T14:38:44.482Z  

```java

class Solution {
    public boolean checkBinary(String s) {
        int i=0;
        while(i<s.length()-1){
            if(s.charAt(i)=='1' && s.charAt(i+1)=='0'){
                for(int j=i+2;j<s.length();j++){
                    if(s.charAt(j)=='1') return false;
                }
            }
            i++;
        }
        return true;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/check-binary-string0402/1)