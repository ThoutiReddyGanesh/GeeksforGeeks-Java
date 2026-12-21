# Calculating Function

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green) ![Rating](https://img.shields.io/badge/Rating-*800-blue) ![Contest](https://img.shields.io/badge/Contest-Codeforces%20Round%20277%20(Div.%202)-orange)

## Problem

A. Calculating Function
 **time limit per test:** 1 second
 **memory limit per test:** 256 megabytes

For a positive integer *n* let's define a function *f* :

 *f* (*n*) =  - 1 + 2 - 3 + .. + ( - 1) *n**n* 

Your task is to calculate *f* (*n*) for a given integer *n*.

Input

The single line contains the positive integer *n* (1 ≤  *n*  ≤ 1015).

Output

Print *f* (*n*) in a single line.

Examples
input
```
4

```
output
```
2

```
input
```
5

```
output
```
-3

```
Note

 *f* (4) =  - 1 + 2 - 3 + 4 = 2

 *f* (5) =  - 1 + 2 - 3 + 4 - 5 =  - 3

## Solution

**Language:** Java  
**Runtime:** 234 ms  
**Memory:** 1100 KB  
**Submitted:** 2026-12-21T04:40:19.130Z  

```java
import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        long n=sc.nextLong();
        long sum=0;
        if(n%2!=0)  sum=-(n+1)/2;
        else sum=n/2;
    System.out.println(sum);
    }
}
```

---

[View on Codeforces](https://codeforces.com/problemset/status?my=on)