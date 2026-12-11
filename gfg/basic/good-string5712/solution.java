class Solution {
    boolean isGoodString(String s) {
        for(int i=0;i<s.length()-1;i++){
            int a=Math.abs(s.charAt(i)-s.charAt(i+1));
            if(a!=1 && a!=25)
                return false;
        }
        return true;
    }
}