
class Solution {
    public boolean checkBinary(String s) {
        int i=0;
        while(i<s.length()-1){
            if(s.charAt(i)=='1' && s.charAt(i+1)=='0'){
                for(int j=i+2;j<s.length();j++){
                    if(s.charAt(j)=='1') return false;
                }
            }
            i++;
        }
        return true;
    }
}
