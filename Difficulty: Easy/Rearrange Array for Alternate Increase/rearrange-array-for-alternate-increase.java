class Solution {
    public boolean formatArray(int[] arr) {
        // code here

        Arrays.sort(arr);
        int n=arr.length;

        for(int i=0;i<n/2;i++){
            if(arr[i]==arr[i+n/2]){
                return false;
            }
        }
        return true;
    }
}
