class Solution {
    public String concatReverse(String s1, String s2) {
        // code here
    StringBuilder sb=new StringBuilder(s1+s2);
    return sb.reverse().toString();
    }
}