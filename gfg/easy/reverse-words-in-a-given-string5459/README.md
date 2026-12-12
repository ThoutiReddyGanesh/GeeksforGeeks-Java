# Reverse Words

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string  **s**, reverse the string without reversing its individual words. Words are separated by dots(.).

- The string may contain leading or trailing dots(.) or multiple dots(.) between two words.
- The returned string should only have a single dot(.) separating the words and no extra dots should be included.

 **Examples :** 

```
Input: s = "i.like.this.program.very.much"
Output: "much.very.program.this.like.i"
Explanation: The words in the input string are reversed while maintaining the dots as separators, resulting in "much.very.program.this.like.i".
```

```
Input: s = "..geeks..for.geeks."
Output: "geeks.for.geeks"
Explanation: After removing extra dots and reversing the whole string, the input string becomes "geeks.for.geeks".
```

```
Input: s = "..home....."
Output: "home"
Explanation: The input string contains only one word with extra dots around it. After removing the extra dots, the output is "home".
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-12T01:53:05.007Z  

```java
class Solution {
    public String reverseWords(String s) {
        // Code here
        String[] arr=s.split("\\.");
        String ans="";

        for(int i=arr.length-1;i>=0;i--){
            if(!arr[i].equals("")){
                if(!ans.equals(""))
                    ans+=".";
                ans+=arr[i];
            }
        }
        return ans;
    }
}  
    
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/reverse-words-in-a-given-string5459/1)