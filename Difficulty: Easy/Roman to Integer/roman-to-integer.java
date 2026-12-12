class Solution {
    public int romanToInteger(String s) {
        // code here
        int a=0,v=0,x=0,l=0,c=0,d=0,m=0;

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='I') a++;
            else if(s.charAt(i)=='V') v++;
            else if(s.charAt(i)=='X') x++;
            else if(s.charAt(i)=='L') l++;
            else if(s.charAt(i)=='C') c++;
            else if(s.charAt(i)=='D') d++;
            else if(s.charAt(i)=='M') m++;
        }

        int ans=(a*1)+(v*5)+(x*10)+(l*50)+(c*100)+(d*500)+(m*1000);

        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(i)=='I' && (s.charAt(i+1)=='V' || s.charAt(i+1)=='X'))
                ans-=2;
            else if(s.charAt(i)=='X' && (s.charAt(i+1)=='L' || s.charAt(i+1)=='C'))
                ans-=20;
            else if(s.charAt(i)=='C' && (s.charAt(i+1)=='D' || s.charAt(i+1)=='M'))
                ans-=200;
        }

        return ans;
    }
}