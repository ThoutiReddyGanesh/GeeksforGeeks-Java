# Jatayu's Balanced Bracket Sequence

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow) ![Rating](https://img.shields.io/badge/Rating-*1300-blue) ![Contest](https://img.shields.io/badge/Contest-Codeforces%20Round%20819%20(Div.%201%20%2B%20Div.%202)%20a-orange)

## Problem

C. Jatayu's Balanced Bracket Sequence
 **time limit per test:** 2 seconds
 **memory limit per test:** 256 megabytes

Last summer, Feluda gifted Lalmohan-Babu a balanced bracket sequence $s$ of length $2 n$.

Topshe was bored during his summer vacations, and hence he decided to draw an undirected graph of $2 n$ vertices using the balanced bracket sequence $s$. For any two distinct vertices $i$ and $j$ ($1 \le i \lt j \le 2 n$), Topshe draws an edge (undirected and unweighted) between these two nodes if and only if the subsegment $s[i \ldots j]$ forms a balanced bracket sequence.

Determine the number of connected components in Topshe's graph.

See the Notes section for definitions of the underlined terms.

Input

Each test contains multiple test cases. The first line contains a single integer $t$ ($1 \le t \le 10^5$) — the number of test cases. Description of the test cases follows.

The first line of each test case contains a single integer $n$ ($1 \le n \le 10^5$) — the number of opening brackets in string $s$.

The second line of each test case contains a string $s$ of length $2 n$ — a balanced bracket sequence consisting of $n$ opening brackets "(", and $n$ closing brackets ")".

It is guaranteed that the sum of $n$ over all test cases does not exceed $10^5$.

Output

For each test case, output a single integer — the number of connected components in Topshe's graph.

Example
input
```
4
1
()
3
()(())
3
((()))
4
(())(())
```
output
```
1
2
3
3

```
Note

Sample explanation:

In the first test case, the graph constructed from the bracket sequence (), is just a graph containing nodes $1$ and $2$ connected by a single edge.

In the second test case, the graph constructed from the bracket sequence ()(()) would be the following (containing two connected components):

Definition of Underlined Terms:

- A sequence of brackets is called balanced if one can turn it into a valid math expression by adding characters $+$ and $1$. For example, sequences (())(), (), and (()(())) are balanced, while)(, ((), and (()))(are not.
- The subsegment $s[l \ldots r]$ denotes the sequence $[s_l, s_{l + 1}, \ldots, s_r]$.
- A connected component is a set of vertices $X$ such that for every two vertices from this set there exists at least one path in the graph connecting these vertices, but adding any other vertex to $X$ violates this rule.

## Solution

**Language:** Java  
**Runtime:** 500 ms  
**Memory:** 1200 KB  
**Submitted:** 2026-12-19T18:47:39.949Z  

```java
import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int tc=sc.nextInt();
        for(int j=0;j<tc;j++){
            int n=sc.nextInt();
            String s=sc.next();
        int c=0;
        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(i)=='(' && s.charAt(i+1)=='(') c++;
        }
        System.out.println(c+1);
        }
    }
}
```

---

[View on Codeforces](https://codeforces.com/problemset/status?my=on)