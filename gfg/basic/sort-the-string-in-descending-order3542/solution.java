class Solution {
    public String reverseSort(String s) {
        char[] ans=s.toCharArray();
        Arrays.sort(ans);

        return new StringBuilder(new String(ans)).reverse().toString();
    }
}