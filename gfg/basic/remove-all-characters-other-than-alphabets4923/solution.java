class Solution {
    public String removeChars(String s) {
        // code here
        String b= s.replaceAll("[^a-zA-Z]","");
        return b;
    }
}