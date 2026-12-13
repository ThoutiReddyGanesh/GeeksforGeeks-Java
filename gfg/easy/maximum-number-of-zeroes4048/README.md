# Maximum Zeros in Number Strings

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array  **arr[]**  of strings where every string represents an integer, the task is to find the number that has the maximum number of zeroes. If there are no zeroes then print  **-1**.

 **Note:** If there are multiple numbers with the same (max) number of zeroes then print the Maximum number among them.

 **Examples:** 

```
Input: arr[] = ["10", "20", "3000", "9999", "200"]
Output: 3000
Explanation: 3000 contains 3 zeros in it.

```

```
Input: arr[] = ["1", "2", "3", "4"]
Output: -1
Explanation: No zero present.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T17:10:49.930Z  

```java
class Solution {
    public String maxZero(ArrayList<String> arr) {
        int max=0;
        String ans="-1";

        for(int i=0;i<arr.size();i++){
            String s=arr.get(i);
            int c=0;

            for(int j=0;j<s.length();j++){
                int d=s.charAt(j)-'0';
                if(d==0){
                    c++;
                }
            }

            if(c>max){
                max=c;
                ans=s;
            }
            else if(c==max && c>0){
                if(s.length()>ans.length() || 
                  (s.length()==ans.length() && s.compareTo(ans)>0)){
                    ans=s;
                }
            }
        }
        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximum-number-of-zeroes4048/1)