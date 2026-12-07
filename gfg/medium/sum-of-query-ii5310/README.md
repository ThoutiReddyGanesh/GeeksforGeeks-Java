# Range Sum Query

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array  **arr[]**  of integers and a 2D array  **queries[][]**, where each query is of the form [l, r], find the sum of all elements from index l to r for each query.

 **Note:**  Array is 1-Indexed.

**Examples :
**

```
Input: arr[] = [1, 2, 3, 4], queries[][] = [[1, 4], [2, 3]]
Output: [10, 5]
Explanation: In the first query we need sum from 1 to 4 which is 1+2+3+4 = 10. In the second query we need sum from 2 to 3 which is 2 + 3 = 5.

```

```
Input: arr[] = [26, 30, 48, 29, 8], queries[][] = [[4, 4], [2, 3]]
Output: [29, 78]
Explanation: In the first query we need sum from 4 to 4 which is 29. In the second query we need sum from 2 to 3 which is 30 + 48 = 78.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T12:57:17.964Z  

```java
class Solution {
    public ArrayList<Integer> querySum(int[] arr, int[][] queries) {
        ArrayList<Integer> al=new ArrayList<>();
        int pre[]=new int[arr.length+1];
        int sum=0;
        for(int i=0;i<arr.length;i++) {
            sum+=arr[i];
            pre[i]=sum;
        }
        for(int i=0;i<queries.length;i++) {
            int st=queries[i][0];
            int end=queries[i][1];
            if(st==1)
                al.add(pre[end-1]);
            else {
                int q_sum=pre[end-1]-pre[st-2];
                al.add(q_sum);
            }
        }
        return al;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sum-of-query-ii5310/1)