# Convert To Zig-Zag

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array  **arr[]**  of distinct elements, rearrange the elements of the array in a zig-zag fashion so that the converted array is in the below form:

arr[0] < arr[1] > arr[2] < arr[3] > arr[4] <...

 **Note:** Modify the given arr[] only. Multiple valid rearrangements may exist, so any one valid rearrangement is acceptable.

 **Examples** 

```
Input: arr[] = [4, 3, 7, 8, 6, 2, 1]
Output: [3, 7, 4, 8, 2, 6, 1]
Explanation:  After modification the array is 3 < 7 > 4 < 8 > 2 < 6 > 1.
```

```
Input: arr[] = [4, 7, 8, 3, 2]
Output: [4, 8, 3, 7, 2]
Explanation: After modification the array will look like 4 < 8 > 3 < 7 > 2.

```

```
Input: arr[] = [2, 8, 1, 7, 5, 9]
Output: [2, 8, 1, 7, 5, 9]
Explanation: The array is already 2 < 8 > 1 < 7 > 5 < 9, so it stays unchanged.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T13:53:00.458Z  

```java
class Solution {
    public void zigZag(int[] arr) {
        // code here
        for(int i=0;i<arr.length-1;i++){
            if(i%2==0){
                if(arr[i]>arr[i+1]){
                    int t=arr[i];
                    arr[i]=arr[i+1];
                    arr[i+1]=t;
                }
            }
            else{
                if(arr[i]<arr[i+1]){
                    int t=arr[i];
                    arr[i]=arr[i+1];
                    arr[i+1]=t;
                }
            }
        }
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/convert-array-into-zig-zag-fashion1638/1)