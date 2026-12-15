class Solution {
    public String maxOdd(String s) {
        // code here
        for(int i=s.length()-1;i>=0;i--){
            int a=s.charAt(i)-'0';
            if(a%2!=0)
                return s.substring(0,i+1);
        }
        return "";
    }
}