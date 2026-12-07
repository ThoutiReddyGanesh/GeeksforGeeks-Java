# Range Sum Queries with Update

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array  **arr[]**  and a 2D array  **queries[][]**, where each query is one of the following two types:

- Type 1: [1, l, r] ->  Return the sum of all elements in the range [l, r] (both inclusive).
- Type 2: [2, index, value] -> Update arr[index] to value.

Return an array containing the answers to all Type 1 queries in the order they appear in queries[][].

 **Note:**  Use 0-based indexing.

 **Examples:** 

```
Input: arr[] = [1, 3, 5, 7, 9, 11], queries = [[1, 0, 2], [2, 3, 17], [1, 0, 5]]
Output: [9, 46]
Explanation: 
Query [1, 0, 2]: The sum of elements from index 0 to 2 is 1 + 3 + 5 = 9.
Query [2, 3, 17]: Update the value at index 3 from 7 to 17.
Query [1, 0, 5]: The sum of elements from index 0 to 5 is 1 + 3 + 5 + 17 + 9 + 11 = 46.

```

```
Input: arr[] = [2, 4, 6, 8], queries[][] = [[1, 1, 3], [2, 2, 10], [1, 0, 2], [2, 0, 5], [1, 0, 3]]
Output: [18, 16, 27]
Explanation: 
Query [1, 1, 3]: The sum of elements from index 1 to 3 is 4 + 6 + 8 = 18.
Query [2, 2, 10]: Update the value at index 2 from 6 to 10.
Query [1, 0, 2]: The sum of elements from index 0 to 2 is 2 + 4 + 10 = 16.
Query [2, 0, 5]: Update the value at index 0 from 2 to 5.
Query [1, 0, 3]: The sum of elements from index 0 to 3 is 5 + 4 + 10 + 8 = 27.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T17:08:27.866Z  

```java
class Solution {
    public ArrayList<Integer> rangeSumQueries(int[] arr, int[][] q) {
        // code here
        ArrayList<Integer> al=new ArrayList<>();
        int pref[]=new int[arr.length+1];
        int pref_sum=0;
        for(int i=0;i<arr.length;i++){
            pref_sum+=arr[i];
            pref[i+1]=pref_sum;
        }
        for(int i=0;i<q.length;i++){
            int t=q[i][0];
            if(t==1){
                int st=q[i][1];
                int end=q[i][2];
                int final_sum=pref[end+1]-pref[st];
                al.add(final_sum);
            }
            else{
                int idx=q[i][1];
                int val=q[i][2];
                int diff=val-arr[idx];
                arr[idx]=val;
                for(int j=idx+1;j<pref.length;j++) pref[j]+=diff;
                }
            }
    return al;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/range-sum-queries2353/1)