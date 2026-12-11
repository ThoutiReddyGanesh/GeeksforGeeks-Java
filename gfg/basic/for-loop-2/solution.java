class Solution {
    public String getEvenCharacters(String s) {
        // code here
        String ans="";
        for(int i=0;i<s.length();i+=2)
            ans+=s.charAt(i);
        return ans;
    }
}