# Roman to Integer

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string  **s**  in Roman number format, your task is to  **convert**  it to an  **integer**. Various symbols and their values are given below.
 **Note:** I = 1, V = 5, X = 10, L = 50, C = 100, D = 500, M = 1000

 **Examples:** 

```
Input: s = "IX"
Output: 9
Explanation: IX is a Roman symbol which represents 10 – 1 = 9.
```

```
Input: s = "XL"
Output: 40
Explanation: XL is a Roman symbol which represents 50 – 10 = 40.
```

```
Input: s = "MCMIV"
Output: 1904
Explanation: M is 1000, CM is 1000 – 100 = 900, and IV is 4. So we have total as 1000 + 900 + 4 = 1904.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-12T01:57:25.926Z  

```java
class Solution {
    public int romanToInteger(String s) {
        // code here
        int a=0,v=0,x=0,l=0,c=0,d=0,m=0;

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='I') a++;
            else if(s.charAt(i)=='V') v++;
            else if(s.charAt(i)=='X') x++;
            else if(s.charAt(i)=='L') l++;
            else if(s.charAt(i)=='C') c++;
            else if(s.charAt(i)=='D') d++;
            else if(s.charAt(i)=='M') m++;
        }

        int ans=(a*1)+(v*5)+(x*10)+(l*50)+(c*100)+(d*500)+(m*1000);

        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(i)=='I' && (s.charAt(i+1)=='V' || s.charAt(i+1)=='X'))
                ans-=2;
            else if(s.charAt(i)=='X' && (s.charAt(i+1)=='L' || s.charAt(i+1)=='C'))
                ans-=20;
            else if(s.charAt(i)=='C' && (s.charAt(i+1)=='D' || s.charAt(i+1)=='M'))
                ans-=200;
        }

        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/roman-number-to-integer3201/1)