# Type of array

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

You are given an array  **arr[]** having unique elements. Your task is to return the type of array described below.

- Return 1 if the array is in ascending order. 
- Return 2 if the array is in descending order
- Return 3 if the array is in descending rotated order
- Return 4 if the array is in ascending rotated order

You may assume that the input array is always one of the four types.

 **Examples:** 

```
Input: arr[] = [2, 1, 5, 4, 3]
Output: 3
Explanation: Descending rotated, rotate 2 times left.
```

```
Input: arr[] = [3, 4, 5, 1, 2]
Output: 4
Explanation: Ascending rotated, rotate 2 times right. 
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T09:45:37.846Z  

```java
class Solution {
    int typeOfArr(int arr[]) {
        

                int n=arr.length;
                int asc=0,desc=0;

                for(int i=0;i<n-1;i++){
                    if(arr[i]>arr[i+1]){
                        asc++;
                    }
                    else{
                        desc++;
                    }
                }

                if(asc==0) return 1;
                if(desc==0) return 2;
                if(asc==1) return 4;
                return 3;
            }
        }

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/type-of-array4605/1)