class Solution {
    static boolean checkTogether(String s) {
        boolean flag = false;
        boolean end = false;

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='0'){
                if(end) return false;
                flag=true;
            }
            else if(flag){
                end=true;
            }
        }

        return true;
    }
}