class Solution {
    public int equalPairs(String s) {
        int a[]=new int[26];

        for(int i=0;i<s.length();i++){
            a[s.charAt(i)-'a']++;
        }

        int c=0;
        for(int i=0;i<26;i++){
            c+=a[i]*a[i];
        }

        return c;
    }
}