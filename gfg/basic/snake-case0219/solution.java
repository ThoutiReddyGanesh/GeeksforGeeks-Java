class Solution {
    public String snakeCase(String s) {
        // code here
        s=s.toLowerCase();
        s=s.replace(" ","_");
        return s;
    }
}