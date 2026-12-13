# Floating Point Number Even or Odd

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a floating point number represented as a string  **s**, determine whether it is even or odd.

- Ignore all trailing zeros in the fractional part.
- If the fractional part becomes empty after removing the trailing zeros, determine the parity using the last digit of the integer part.
- Otherwise, determine the parity using the last non-zero digit of the fractional part.

It is guaranteed that s contains at least one non-zero digit. Return true if the number is even, otherwise return false.

 **Examples:** 

```
Input: s = "97.8"
Output: true
Explanation: The last significant digit is 8, which is even.
```

```
Input: s = "100.70"
Output: false
Explanation: Trailing zeros after the decimal point are ignored. The last significant digit is 7, which is odd.

```

```
Input: s = "990.00"
Output: true
Explanation: After removing the trailing zeros from the fractional part, the number becomes 990. Since the last digit of the integer part is 0, its parity is even, so the answer is true.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T12:39:12.089Z  

```java
class Solution {
    public boolean isEven(String s) {
        // code here
        int i=s.length()-1;

        while(s.charAt(i)=='0'){
            i--;
        }

        if(s.charAt(i)=='.'){
            i--;
        }

        int x=s.charAt(i)-'0';

        return x%2==0;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/floating-point-number-even-or-odd0146/1)