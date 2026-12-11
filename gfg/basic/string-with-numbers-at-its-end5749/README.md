# String with Number at End

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given string  **s**  that is appended with a number at last. The task is to check whether the length of string excluding that number is equal to that number.

 **Examples:** 

```
Input:  s = "geeks5"
Output: 1
Explanation: Length of geeks is 5 and the last number is also 5.
```

```
Input:  s = "geek5"
Output: 0
Explanation: Length of geek is 4 and the last number is 5.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T14:03:27.865Z  

```java
class Solution {
    int isSame(String s) {
        char[] a=s.toCharArray();
        String ans="";
        String bas="";
        int i=0;

        while(i<a.length){
            if(a[i]>='0' && a[i]<='9')
                ans+=a[i];
            else
                bas+=a[i];

            i++;
        }

        ans=ans.replaceFirst("^0+(?!$)","");

        if(ans.equals(String.valueOf(bas.length())))
            return 1;

        return 0;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/string-with-numbers-at-its-end5749/1)