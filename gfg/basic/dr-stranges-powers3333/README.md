# Binary Addition of 1

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a binary string  **s**. Return binary addition of the string with '1'.

 **Examples:** 

```
Input: s = "1010"
Output: "1011"
Explanation: The decimal equivalent of given s is 10, adding 1 gives 11, its binary representation is "1011".
```

```
Input: s = "111"
Output: "1000"
Explanation: The decimal equivalent of given s is 7, adding 1 gives 8, its binary representation is "1000".
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T14:51:44.781Z  

```java
class Solution {
    public String binaryAdd(String s) {
        char[] ans=s.toCharArray();

        for(int i=ans.length-1;i>=0;i--){
            if(ans[i]=='0'){
                ans[i]='1';
                return new String(ans);
            }
            else ans[i]='0';
        }
    return "1"+new String(ans);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/dr-stranges-powers3333/1)