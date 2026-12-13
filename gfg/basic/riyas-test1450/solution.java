class Solution {
    public boolean halvesMatch(String s) {
        // code here
        int n=s.length();
        int a[]=new int[26];
        int b[]=new int[26];

        for(int i=0;i<n/2;i++){
            a[s.charAt(i)-'a']++;
        }

        for(int i=(n+1)/2;i<n;i++){
            b[s.charAt(i)-'a']++;
        }

        for(int i=0;i<26;i++){
            if(a[i]!=b[i]) return false;
        }

        return true;
    }
}