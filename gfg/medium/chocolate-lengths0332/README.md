# chocolate-lengths0332

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T19:03:51.088Z  

```java
class Solution {
    public int equalLength(int[] arr) {
        int x=arr[0];
        for(int i=1;i<arr.length;i++){
            int y=arr[i];
            while(y!=0){
                int temp=y;
                y=x%y;
                x=temp;
            }
        }
        return x;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/chocolate-lengths0332/1)