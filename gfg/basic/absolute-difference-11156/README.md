# Absolute Digit Diff 1 in Array

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array  **arr[]** and a number **k,** find all the numbers less than  **k** that have at least two digits and the absolute difference between every adjacent digit of that number should be  **1**.

 **Note:** Return an empty list if no such number is present.

 **Examples:** 

```
Input: arr[] = [7, 98, 56, 43, 45, 23, 12, 8], k = 54
Output: [43, 45, 23, 12]
Explanation: 43 45 23 12 all these numbers have adjacent digits diff as 1 and they are less than 54.
```

```
Input: arr[] = [87, 89, 45, 235, 465, 765, 123, 987, 499, 655], k = 1000
Output: [87, 89, 45, 765, 123, 987]
Explanation: 87 89 45 765 123 987 all these numbers have adjacent digits diff as 1 and they are less than 1000.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T13:28:26.164Z  

```java
class Solution {

    int[] getDigitDiff1AndLessK(int[] arr, int k) {
        // code here
        ArrayList<Integer> al=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(arr[i]<k && arr[i]>=10){
                int temp=arr[i];
                boolean flag=true;
                while(temp>=10){
                    int a=temp%10;
                    temp=temp/10;
                    int b=temp%10;
                    if(Math.abs(a-b)!=1){
                        flag=false;
                        break;
                    }
                }
                if(flag) al.add(arr[i]);
            }
        }
        int nums[]=new int[al.size()];
        for(int i=0;i<al.size();i++){
            nums[i]=al.get(i);
        }
        return nums;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/absolute-difference-11156/1)