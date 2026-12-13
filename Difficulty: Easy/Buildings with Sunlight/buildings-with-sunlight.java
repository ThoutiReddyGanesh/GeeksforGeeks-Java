class Solution {
    public int visibleBuildings(int[] arr) {
        // code here
        int max=0;
        int c=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]>=max){
                c++;
                max=arr[i];
            }
        }
        return c;
    }
}