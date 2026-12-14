# Array Leaders

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array  **arr[]**  of non-negative integers, find all the leaders in the array.

- An element is considered a leader if it is greater than or equal to all the elements to its right side.
- The rightmost element is always a leader.

 **Note** : The leaders must be returned in the same relative order as they appear in the original array.

**Examples:
**

```
Input: arr[] = [16, 17, 4, 3, 5, 2]
Output: [17, 5, 2]
Explanation: Note that there is nothing greater on the right side of 17, 5 and, 2.

```

```
Input: arr[] = [10, 4, 2, 4, 1]
Output: [10, 4, 4, 1]
Explanation: Note that both of the 4s are in output, as to be a leader an equal element is also allowed on the right. side
```

```
Input: arr[] = [5, 10, 20, 40]
Output: [40]
Explanation: When an array is sorted in increasing order, only the rightmost element is leader.
```

```
Input: arr[] = [30, 10, 10, 5]
Output: [30, 10, 10, 5]
Explanation: When an array is sorted in non-increasing order, all elements are leaders.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T16:02:56.829Z  

```java
class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
        ArrayList<Integer> al=new ArrayList<>();

        int i=arr.length-1;
        int max=arr[i];
        al.add(max);

        i--;

        while(i>=0){
            if(arr[i]>=max){
                al.add(arr[i]);
                max=arr[i];
            }
            i--;
        }

        Collections.reverse(al);
        return al;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/leaders-in-an-array-1587115620/1)