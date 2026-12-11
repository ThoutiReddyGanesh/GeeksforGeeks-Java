class Solution {
    public int lastWordLen(String s) {
        // code here
         String a[]=s.split(" ");
         String b=a[a.length-1];
        return b.length();
    }
}