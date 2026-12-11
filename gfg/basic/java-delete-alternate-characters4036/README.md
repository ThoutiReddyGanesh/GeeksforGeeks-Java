# Delete Alternate Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string  **s**  as input. Delete the characters at odd indices of the string and return the modified string.

 **Examples :** 

```
Input: s = "Geeks"
Output: "Ges" 
Explanation: Deleted "e" at index 1 and "k" at index 3.

```

```
Input: s = "GeeksforGeeks"
Output: "GesoGes"
Explanation: Deleted e, k, f, r, e, k at index 1, 3, 5, 7, 9, 11.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T13:25:35.821Z  

```java
class Solution {
    static String delAlternate(String s) {
        // code here
        String ans="";
        char arr[]=s.toCharArray();
        for(int i=0;i<arr.length;i++){
            if(i%2==0) ans+=arr[i];
        }
    return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/java-delete-alternate-characters4036/1)