# Factorials in Array

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array  **arr[]**  containing  **n**  integers, return a list containing all elements from the array that are factorial numbers of some positive integer.

- If a factorial appears multiple times, include all occurrences in the output.
- Preserve the original order.

 **Examples :** 

```
Input: arr[] = [2, 1, 5, 9]
Output: [2, 1]
Explanation: 
2 is the factorial of 2, i.e. 2! = 1 * 2 = 2
1 is the factorial of 1, i.e. 1! = 1
```

```
Input: arr[] = [2, 5, 3, 6, 9, 12, 24]
Output: [2, 6, 24] 
Explanation:
2 is the factorial of 2, i.e. 2! = 1 x 2 = 2 
6 is the factorial of 3, i.e. 3! = 1 × 2 × 3 = 6
24 is the factorial of 4, i.e. 4! = 1 × 2 × 3 × 4 = 24
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T18:17:13.773Z  

```java
class Solution {
    public List<Integer> factorialNumbers(List<Integer> arr) {
        ArrayList<Integer> al=new ArrayList<>();
        for(int j=0;j<arr.size();j++){
            int fact=1;
            for(int i=1;i<=arr.get(j);i++){
                fact=fact*i;
                if(fact==arr.get(j)){
                    al.add(arr.get(j));
                    break;
                }
                if(fact>arr.get(j))break;
            }
        }
        return al;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/factorial-number2446/1)