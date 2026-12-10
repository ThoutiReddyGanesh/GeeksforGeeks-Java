# Search Pattern (Rabin-Karp Algorithm)

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given two strings:

- A text string in which you want to search.
- A pattern string that you are looking for within the text.

Return all  **positions**  (0-based indexing) where the `pattern` occurs as a substring in the  **`text`**.

 **Note:**  If the pattern does not occur in text, return an empty list.

 **Examples:** 

```
Input: text = "geeksforgeeks", pattern = "geek"
Output: [0, 8]
Explanation: The string "geek" occurs twice in text, one starts at index 0 and the other at index 8.
```

```
Input: text = "aabaacaadaabaaba", pattern = "aaba"
Output: [0, 9, 12]
Explanation: 

```

 **Constraints:** 
1 ≤ text.size() ≤ 106
1 ≤ pattern.size() ≤ text.size()
Both the strings consist of lowercase English alphabets.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T04:19:38.042Z  

```java
class Solution {
    public ArrayList<Integer> rabinKarp(String s, String p) {
        // Code here
    ArrayList<Integer> al=new ArrayList<>();
    long base=26;
    long power=1;
    long s_hash=0;
    long p_hash=0;
    
    for(int i=0;i<p.length()-1;i++){
        power=power*base;
    }
    for(int i=0;i<p.length();i++){
        s_hash=(s_hash*base)+s.charAt(i);
        p_hash=(p_hash*base)+p.charAt(i);
    }
    int i=0;
    for(i=0;i<s.length()-p.length();i++){
        if(s_hash==p_hash){
            if(s.substring(i,i+p.length()).equals(p))
            al.add(i);
        }
        s_hash=((s_hash-(power*s.charAt(i)))*base)+s.charAt(i+p.length());
    }
     if(s_hash==p_hash){
            if(s.substring(i,i+p.length()).equals(p))
            al.add(i);
     }
    return al;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/search-pattern-rabin-karp-algorithm--141631/1)