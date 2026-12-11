class Solution {
    Boolean allCharactersSame(String s) {
        // code here
        char []ans=s.toCharArray();
        for(int i=0;i<ans.length-1;i++){
            if(ans[i]!=ans[i+1]) return false;
        }
    return true;
    }
}