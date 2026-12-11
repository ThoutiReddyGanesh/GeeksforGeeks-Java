class Solution {
    public boolean checkDuck(String s) {
        // code here
      char []ans=s.toCharArray();
              int c=0;
              if(ans[0]=='0') return false;
              for(int i=1;i<ans.length;i++){
                  if(ans[i]=='0')c++;
                  if(c>=1) return true;
                  
              }
            return false;
    }
}