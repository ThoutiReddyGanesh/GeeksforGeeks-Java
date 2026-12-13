# Odd to Largest Even with One Swap

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an odd number in the form of string, the task is to make largest even number possible from the given number provided one is allowed to do exactly only one swap operation, if no such number is possible then return the input string itself.

 **Examples** 

```
Input: s = 4543
Output: 4534
Explanation: Swap second 4 and 3.
```

```
Input: s = 1539
Output: 1539
Explanation: No even no. present.
```

  **Constraints:** 
1 <= Length of odd number string<= 105

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T12:16:19.322Z  

```java
class Solution {
    public String makeEven(String s) {

        int last=s.length()-1;
        char a[]=s.toCharArray();

        for(int i=0;i<last;i++){
            if(a[i]%2==0 && a[i]<a[last]){
                char t=a[i];
                a[i]=a[last];
                a[last]=t;
                return new String(a);
            }
        }

        for(int i=last-1;i>=0;i--){
            if(a[i]%2==0){
                char t=a[i];
                a[i]=a[last];
                a[last]=t;
                return new String(a);
            }
        }

        return s;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/odd-to-even0537/1)