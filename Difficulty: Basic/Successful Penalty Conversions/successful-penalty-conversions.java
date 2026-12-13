class Solution {
    public int countCoversions(String s) {
        // code here
        int c=0;
        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(i)=='2' && s.charAt(i+1)=='1'){
                c++;
            }
        }
        return c;
    }
}