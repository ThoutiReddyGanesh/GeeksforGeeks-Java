class Solution {
    boolean divisibleBy4(String s) {
        int n=s.length();
        if(n==1) return (s.charAt(0)-'0')%4==0;
        int rev=0;
        int c=0;
        for(int i=n-1;i>=0;i--){
            if(c==2) break;
            int rem=s.charAt(i)-'0';
            rev=rev*10+rem;
            c++;
        }
        rev=(rev%10)*10+(rev/10);
        if(rev%4==0) return true;
        return false;
    }
}