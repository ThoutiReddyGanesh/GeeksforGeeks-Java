class Solution {
    String firstAlphabet(String s) {
        // code here
        String ans="";
        for(int i=0;i<s.length();i++){
            if(i==0 || s.charAt(i-1)==' ')
                ans+=s.charAt(i);
        }
        return ans;
    }
};