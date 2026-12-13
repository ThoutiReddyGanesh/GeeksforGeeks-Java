class Solution {
    public int maxConsecBits(int[] arr) {
        int i=0,j=0,max=0;
        while(j<arr.length){
            if(arr[i]==arr[j]){
                max=Math.max(max,j-i+1);
                j++;
            }
            else{
                i=j;
                j++;
            }
        }
        return max;
    }
}