class Solution {
    public int findSum(int n) {
        // code here
        String s = String.valueOf(n);
        String max = s.replace('5','6');
        String min = s.replace('6','5');
        return Integer.parseInt(max) + Integer.parseInt(min);
    }
}     