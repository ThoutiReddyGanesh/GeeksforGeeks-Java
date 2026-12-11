# Keypad Typing

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string  **s**  consisting of lowercase English letters. Each letter corresponds to a number on a standard keypad, as shown in the figure. Replace every character in s with its corresponding keypad number and return the resulting numeric string.

 **Examples:** 

```
Input: s = "geeksforgeeks"
Output: 4335736743357
Explanation: Each character in the string "geeksforgeeks" is converted to its corresponding digit based on the keypad, and the digits are concatenated in order. This results in the number 4335736743357, which is the required decimal representation.

```

```
Input: s = "geeksquiz"
Output: 433577849
Explanation: Each character in the string "geeksquiz" is converted to its corresponding digit based on the keypad, and the digits are concatenated in order. This results in the number 433577849, which is the required decimal representation.
```

 **Constraints:** 
1 ≤ s.size() ≤ 100

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T13:32:19.999Z  

```java
class Solution {
    public String printNumber(String s) {
        String ans="";
        String arr[]={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        for(int i=0;i<s.length();i++){
            for(int j=0;j<arr.length;j++){
                if(arr[j].indexOf(s.charAt(i))!=-1){
                    ans+=j;
                    break;
                }
            }
        }
        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/keypad-typing0119/1)