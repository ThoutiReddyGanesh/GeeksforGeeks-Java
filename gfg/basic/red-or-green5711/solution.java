class Solution {
    public int redOrGreen(String s) {
        // code here
        int b=s.length()-1;
        char []ans=s.toCharArray();
        int c=0;
        int d=0;
        for(int i=0;i<ans.length;i++){
            if(ans[i]=='R') c++;
            else d++;
        }
  
        if(d>c) return c;
    return d;
    }
}