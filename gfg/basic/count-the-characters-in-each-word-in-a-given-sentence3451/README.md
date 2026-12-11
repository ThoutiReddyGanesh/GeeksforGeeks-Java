# Word Lengths

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a sentence **s**  consisting of words formed using English letters and separated by a single space, return an array containing the length of each word in the order they appear in the sentence.

 **Examples:** 

```
Input: s = "the quick brown fox"
Output: 3 5 5 3
Explanation: The words are "the", "quick", "brown", and "fox", whose lengths are 3, 5, 5, and 3 respectively.

```

```
Input: s = "geeks for geeks"
Output: 5 3 5
Explanation: The words are "geeks", "for", and "geeks", whose lengths are 5, 3, and 5 respectively.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T16:58:19.383Z  

```java
class Solution {
    ArrayList<Integer> wordLengths(String s) {
        // code here
         ArrayList<Integer> al = new ArrayList<>();
        String[] arr = s.split(" ");
        for(int i=0;i<arr.length;i++){
            al.add(arr[i].length());
        }
        return al;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-the-characters-in-each-word-in-a-given-sentence3451/1)