# Shortest Direction

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string  **s**  representing a sequence of moves starting from the origin (0, 0), where:

- 'N' represents a move one unit north.
- 'S' represents a move one unit south.
- 'E' represents a move one unit east.
- 'W' represents a move one unit west.

Find the shortest possible sequence of moves that starts from (0, 0) and ends at the same final position as the original sequence.

- If there are multiple shortest sequences, return the lexicographically smallest one.
- The returned string should contain only the minimum number of moves required to reach the final destination.

 **Examples:** 

```
Input: s = "SSSNEEEW"
Output: EESS
Explanation: Following the path SSSNEEEW and EESS gets you at the same final point. There's no shorter path possible.

```

```
Input: s = "NESNWES"
Output: E
Explanation: Following the path NESNWES and E gets you at the same final point. There's no shorter path possible.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T15:22:11.182Z  

```java
class Solution {
    public String shortestPath(String s) {
        int n=0,south=0,e=0,w=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='N') n++;
            else if(s.charAt(i)=='S') south++;
            else if(s.charAt(i)=='E') e++;
            else w++;
        }

        int a=Math.min(n,south);
        n-=a;
        south-=a;

        int b=Math.min(e,w);
        e-=b;
        w-=b;

        StringBuilder ans=new StringBuilder();
        for(int i=0;i<e;i++) ans.append('E');
        for(int i=0;i<n;i++) ans.append('N');
        for(int i=0;i<south;i++) ans.append('S');
        for(int i=0;i<w;i++) ans.append('W');

        return ans.toString();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/shortest-direction4201/1)