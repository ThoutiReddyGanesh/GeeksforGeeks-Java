class Solution {
    int lowerBound(int[] arr, int target) {
        // code here
        int i=0,j=arr.length-1;
        int ans=arr.length;

        while(i<=j){
            int mid=(i+j)/2;

            if(arr[mid]>=target){
                ans=mid;
                j=mid-1;
            }
            else{
                i=mid+1;
            }
        }
        return ans;
    }
}
