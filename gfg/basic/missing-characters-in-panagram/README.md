# Missing Characters in Panagram

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string s, find the missing characters required to make it a pangram (a sentence containing every letter of the English alphabet at least once).

Return all missing characters in lowercase and in lexicographical order. If the given string is already a pangram, return -1.

 **Examples:** 

```
Input: s = Abcdefghijklmnopqrstuvwxy
Output: z
Explanation: All alphabets except "z" are present in the string.

```

```
Input: s = Abc
Output: defghijklmnopqrstuvwxyz
```

 **Constraints:** 
1 <= |s| <= 104

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T12:21:58.502Z  

```java
class Solution {
    public static String missingPanagram(String s) {
        // code here
        HashSet<Character> hs=new HashSet<>();
        for(char c='a';c<='z';c++) hs.add(c);

        for(int i=0;i<s.length();i++){
            char c=Character.toLowerCase(s.charAt(i));
            hs.remove(c);
        }

        String ans="";
        for(char c='a';c<='z';c++){
            if(hs.contains(c)) ans+=c;
        }

        if(ans.length()==0) return "-1";
        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/missing-characters-in-panagram/1)