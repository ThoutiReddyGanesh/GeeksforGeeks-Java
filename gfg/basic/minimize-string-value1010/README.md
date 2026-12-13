# Minimum String Value After K Removals

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string of lowercase alphabets and a number k, the task is to find the minimum  **value**  of the string after removal of ‘k’ characters. The  **value**  of a string is defined as the sum of squares of the count of each distinct character.
For example, consider the string “geeks”, here frequencies of characters are g -> 1, e -> 2, k -> 1, s -> 1 and value of the string is 12 + 22 + 12 + 12 = 7

 **Examples:** 

```
Input: s = "abccc", k = 1
Output: 6
Explanation: Remove one 'c', then frequencies become a -> 1, b -> 1, c -> 2 and the value becomes 12 + 12 + 22 = 6

```

```
Input: s = "aaab", k = 2
Output: 2
Explanation: Remove 2 'a's, then frequencies become a -> 1, b -> 1 and value becomes 12 + 12 = 2
```

 **Constraints:** 
1 ≤ k, |s| ≤ 104

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T12:26:25.520Z  

```java
class Solution {
    int minValue(String s, int k) {
        // code here
        int a[]=new int[26];

        for(int i=0;i<s.length();i++){
            a[s.charAt(i)-'a']++;
        }

        while(k>0){
            int max=0;
            int ind=-1;

            for(int i=0;i<26;i++){
                if(a[i]>max){
                    max=a[i];
                    ind=i;
                }
            }

            if(ind==-1) break;

            a[ind]--;
            k--;
        }

        int ans=0;
        for(int i=0;i<26;i++){
            ans+=a[i]*a[i];
        }

        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimize-string-value1010/1)