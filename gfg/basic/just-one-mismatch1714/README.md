# Just One Mismatch

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string  **s**  and an array of strings  **arr[]**, find if any string in arr[] of the same length as s differs from it at exactly one position. 

 **Examples:** 

```
Input: arr[] = ["bana", "apple", "banaba", "bonaba"], s = "banana"
Output: true
Explanation: "banana" and "banaba" have the same length and differ at exactly one position.
```

```
Input: arr[] = ["bana", "apple", "banaba", "bonanzo"], s = "apple"
Output: false
Explanation: No string in the array differs from "apple" by exactly one character.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T12:50:49.017Z  

```java
class Solution {
    public boolean isStringExist(String s, String[] arr) {
        // code here
        for(int i=0;i<arr.length;i++){
            if(arr[i].length()!=s.length()) continue;

            int c=0;
            for(int j=0;j<s.length();j++){
                if(s.charAt(j)!=arr[i].charAt(j)){
                    c++;
                }
            }

            if(c==1) return true;
        }
        return false;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/just-one-mismatch1714/1)