# Largest from Digits

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array  **arr[]** of numbers from  **0 to 9**. Rearrange elements of the array such that after combining all the elements of the array, the number formed is maximum.

Return the resulting number in the form of a string.

 **Examples:** 

```
Input: arr[] = [9, 0, 1, 3, 0]
Output: 93100
Explanation: Largest is 93100 which can be formed from array digits.
```

```
Input: arr[] = [1, 2, 3]
Output: 321
Explanation: Largest is 321 which can be formed from array digits.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T03:09:56.307Z  

```java
class Solution {
    public String maxNumber(int arr[]) {
        // code here.
        Arrays.sort(arr);
        StringBuilder sb=new StringBuilder();

        for(int i=arr.length-1;i>=0;i--){
            sb.append(arr[i]);
        }

        return sb.toString();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/form-largest-number-from-digits5430/1)