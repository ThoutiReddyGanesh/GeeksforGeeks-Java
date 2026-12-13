class Solution {
    public int maxVal(List<Integer> arr) {
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;

        for(int i=0;i<arr.size();i++){
            int val=arr.get(i)-i;
            max=Math.max(max,val);
            min=Math.min(min,val);
        }
        return max-min;
    }
}