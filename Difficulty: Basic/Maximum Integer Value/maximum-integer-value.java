class Solution {
    public int maximumIntegerValue(String s) {
        return fun(s,1,s.charAt(0)-'0');
    }

    int fun(String s,int i,int sum) {
        if(i==s.length()) return sum;

        int x=s.charAt(i)-'0';

        int a=fun(s,i+1,sum+x);
        int b=fun(s,i+1,sum*x);

        return Math.max(a,b);
    }
}