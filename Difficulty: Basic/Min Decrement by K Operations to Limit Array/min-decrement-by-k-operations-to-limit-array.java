class Solution {
    public int minOps(int[] arr, int k) {
        // code here
        int c=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>k){
                c+=(arr[i]-1)/k;
            }
        }
        return c;
    }
}