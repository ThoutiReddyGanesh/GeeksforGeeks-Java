class Solution {
    int countCamelCase(String s) {
        String a=s.replaceAll("[^A-Z]","");
        return a.length();
    }
}