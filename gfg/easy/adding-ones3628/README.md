# Suffix Increment Updates

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Consider an array arr[] of size n, initially containing all zeros. You are also given an array  **updates[]**  of k non-negative integers, where each value satisfies 0 ≤ j < n.

For each value j in updates[], add 1 to every element arr[i] whose index satisfies i ≥ j. The indices in updates[] are 0-based.

Perform all the updates and modify arr[] accordingly.

 **Examples:** 

```
Input: n = 3, updates[] = [0, 0, 1, 2]
Output: [2, 3, 4]
Explanation: Initially, arr[] = [0, 0, 0]. After the first update 0, the array becomes [1, 1, 1]. After the second update 0, it becomes [2, 2, 2]. The update 1 increments all elements from index 1 onward, giving [2, 3, 3]. Finally, the update 2 increments all elements from index 2 onward, resulting in [2, 3, 4].
```

```
Input: n = 2, updates[] = [1, 1, 1]
Output: [0, 3] 
Explanation: Initially, arr[] = [0, 0]. After the first update 1, the array becomes [0, 1]. After the second update 1, it becomes [0, 2]. After the third update 1, it becomes [0, 3].
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T18:23:21.725Z  

```java
class Solution {
    public ArrayList<Integer> update(int n, int[] updates) {
        int arr[]=new int[n];
        for(int i=0;i<updates.length;i++){
            arr[updates[i]]++;
        }
        for(int i=1;i<n;i++){
            arr[i]+=arr[i-1];
        }
        ArrayList<Integer> al=new ArrayList<>();
        for(int i=0;i<n;i++){
            al.add(arr[i]);
        }
        return al;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/adding-ones3628/1)