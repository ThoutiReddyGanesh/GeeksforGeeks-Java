# Concatenate List of Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array  **arr[]**  of lower case English characters as strings, merge all of them into a string. Note that the size of every string in the input array is 1 only.

 **Examples:** 

```
Input: arr[] = ["g", "e", "e", "k", "s", "f", "o", "r", "g", "e", "e", "k", "s"]
Output: geeksforgeeks
Explanation: combined all the characters to form a single string.

```

```
Input: arr[] = ["e", "e", "b", "a"]
Output: eeba
Explanation: combined all the characters to form a single string. 
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T14:19:50.623Z  

```java
class Solution {
    public String charToStr(String[] arr) {
        StringBuilder ans=new StringBuilder();

        for(String x:arr)
            ans.append(x);

        return ans.toString();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/convert-a-list-of-characters-into-a-string5142/1)