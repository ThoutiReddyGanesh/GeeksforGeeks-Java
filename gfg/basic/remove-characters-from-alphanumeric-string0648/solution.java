class Solution {
    String removeCharacters(String s) {
        // code here
        return s.replaceAll("[^0-9]","");
    }
}