class Solution {
    String modify(String s) {
      char a=s.charAt(0);
    char b=Character.toLowerCase(a);
        if(s.charAt(0)==b) return s.toLowerCase();
         return s.toUpperCase();
    }
}