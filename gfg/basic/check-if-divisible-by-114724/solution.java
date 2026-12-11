class Solution {
    public boolean divisibleBy11(String s) {
        // code here
        int a=0,b=0;
        for(int i=0;i<s.length();i++){
            if(i%2==0) a+=s.charAt(i)-'0';
            else b+=s.charAt(i)-'0';
        }
        return Math.abs(a-b)%11==0;
    }
};