class Solution {
    public int binarySubstring(String s) {
        int d=0,c=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='1'){
                d+=c;
                c++;
            }
        }
        return d;
    }
}