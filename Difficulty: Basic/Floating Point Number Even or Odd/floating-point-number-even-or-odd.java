class Solution {
    public boolean isEven(String s) {
        // code here
        int i=s.length()-1;

        while(s.charAt(i)=='0'){
            i--;
        }

        if(s.charAt(i)=='.'){
            i--;
        }

        int x=s.charAt(i)-'0';

        return x%2==0;
    }
}