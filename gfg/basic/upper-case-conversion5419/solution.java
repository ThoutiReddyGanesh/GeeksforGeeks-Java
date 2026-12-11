class Solution {
    public String convert(String s) {
        String ans="";
        for(int i=0;i<s.length();i++){
            if(i==0 || s.charAt(i-1)==' ')
                ans=ans+Character.toUpperCase(s.charAt(i));
            else ans=ans+s.charAt(i);
        }
        return ans;
    }
}