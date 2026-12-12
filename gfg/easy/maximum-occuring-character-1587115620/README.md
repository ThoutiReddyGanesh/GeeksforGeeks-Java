# Most Frequent Character

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string  **s**  of lowercase English letters, find the character that occurs the most. If more than one character has the maximum frequency, return the lexicographically smallest one.

 **Examples:** 

```
Input: s = "testsample"
Output: 'e'
Explanation: 'e' is the character which is having the highest frequency.
```

```
Input: s = "output"
Output: 't'
Explanation: 't' and 'u' are the characters with the same frequency, but 't' is lexicographically smaller.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-12T03:07:20.382Z  

```java
class Solution {
    public char maxOccurringChar(String s) {
        // code here
        HashMap<Character,Integer> hm=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            hm.put(c,hm.getOrDefault(c,0)+1);
        }

        char ans='z';
        int max=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(hm.get(c)>max){
                max=hm.get(c);
                ans=c;
            }
            else if(hm.get(c)==max && c<ans)
                ans=c;
        }
    return ans;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximum-occuring-character-1587115620/1)