class Solution {
    public String binaryAdd(String s) {
        char[] ans=s.toCharArray();

        for(int i=ans.length-1;i>=0;i--){
            if(ans[i]=='0'){
                ans[i]='1';
                return new String(ans);
            }
            else ans[i]='0';
        }
    return "1"+new String(ans);
    }
}