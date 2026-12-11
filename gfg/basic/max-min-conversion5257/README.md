# Max-Min Conversion

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a positive integer  **n**, you can perform an operation any number of times by changing any digit 5 to 6 or any digit 6 to 5.

Determine the maximum and minimum numbers that can be formed after performing these operations and return the sum of these two numbers.

 **Examples:** 

```
Input: n = 35
Output: 71
Explanation: The maximum number that can be formed is 36 by changing 5 to 6, while the minimum number remains 35. Therefore, the required sum is 36 + 35 = 71.
```

```
Input: n = 22
Output: 44
Explanation: Since the number contains neither 5 nor 6, both the maximum and minimum numbers remain 22. Hence, the required sum is 22 + 22 = 44.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T17:17:23.773Z  

```java
class Solution {
    public int findSum(int n) {
        // code here
        String s = String.valueOf(n);
        String max = s.replace('5','6');
        String min = s.replace('6','5');
        return Integer.parseInt(max) + Integer.parseInt(min);
    }
}     
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/max-min-conversion5257/1)