class Solution {
    public boolean isPalindrome(String a) {
        // code here
        String s=a.toLowerCase();
        StringBuilder sb=new StringBuilder(s);
        if(s.equals(sb.reverse().toString())) return true;
    return false;
    }
}