class Solution {
    public static int findClosest(int[] arr,int k) {
        int min=Integer.MAX_VALUE;
        int ans=0;

        for(int i=0;i<arr.length;i++){
            int diff=Math.abs(arr[i]-k);
            if(diff<min){
                min=diff;
                ans=arr[i];
            }
            else if(diff==min){
                ans=Math.max(ans,arr[i]);
            }
        }
        return ans;
    }
}