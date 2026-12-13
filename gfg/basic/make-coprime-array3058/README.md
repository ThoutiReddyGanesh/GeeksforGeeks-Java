# Make Co-prime Array

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array of elements, find the minimum number of insertions to convert the given array into a co-prime array adjacent pair-wise. 

 **Examples:** 

```
Input: arr[] = [2, 7, 28]
Output: 1
Explanation: Here, 1st pair = {2, 7} are co-primes(gcd(2, 7) = 1). 2nd pair = [7, 28] are not co-primes, insert 9 between them. gcd(7, 9) = 1 and gcd(9, 28) = 1.
```

```
Input: arr[] = [5, 10, 20]
Output : 2
Explanation: Here, there is no pair which are co-primes. Insert 7 between (5, 10) and 1 between (10, 20).
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T10:32:29.153Z  

```java
class Solution {
    // code here

    public int countCoPrime(int[] arr) {
        int c=0;

        for(int i=0;i<arr.length-1;i++){
            if(gcd(arr[i],arr[i+1])!=1){
                c++;
            }
        }

        return c;
    }

    int gcd(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/make-coprime-array3058/1)