# Winner in Pairwise Army Battles

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Two armies, A and B, have the same number of soldiers. The power of their soldiers is given by  **arr1[]**  and  **arr2[]**, where the ith soldier of Army A fights only the ith soldier of Army B.

- If arr1[i] > arr2[i], Army A wins the battle.
- If arr1[i] < arr2[i], Army B wins the battle.
- If arr1[i] == arr2[i], both soldiers are eliminated.

Return " **A** " if Army A wins more battles, " **B** " if Army B wins more battles, otherwise return " **DRAW** "

 **Examples:** 

```
Input: arr1[] = [2, 2], arr2[] = [5, 5]
Output: "B"
Explanation: 
Battle 1: 2 < 5, so Army B wins.
Battle 2: 2 < 5, so Army B wins.
Army B wins 2 battles, while Army A wins 0 battles. Therefore, the winner is "B".

```

```
Input: arr1[] = [9], arr2[] = [8]  
Output: "A"
Explanation: 
Battle 1: 9 > 8, so Army A wins.
Army A wins 1 battle, while Army B wins 0 battles. Therefore, the winner is "A".

```

 **Constraints:** 
1 ≤ arr1.size() ≤ 106
0 ≤ arr1[i], arr2[i] ≤ 105

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T09:53:26.110Z  

```java
class Solution {
    public String countryAtWar(int[] arr1, int[] arr2) {
        // code here
        int i=0;
        int j=0;
        int a=0;
        int b=0;
        while(i<arr1.length && j<arr2.length){
            if(arr1[i]>arr2[j]) a++;
            else if(arr1[i]<arr2[j]) b++;
     
            i++;
            j++;
        }
        if(a>b) return "A";
        else if(a<b) return "B";
 return "DRAW";
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/countries-at-war2936/1)