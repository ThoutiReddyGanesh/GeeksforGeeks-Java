class Solution {
    public boolean checkBinary(String s) {
        // code here
        int i=s.indexOf('1');
        int j=s.lastIndexOf('1');

        if(i==-1) return true;

        return s.substring(i,j+1).indexOf('0')==-1;
    }
}