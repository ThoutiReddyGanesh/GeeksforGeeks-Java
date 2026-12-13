class Solution {
    public int shortestUnorderedSubarray(int arr[]) {
        // Code Here
        for(int i=1;i<arr.length-1;i++){
            if((arr[i]>arr[i-1] && arr[i]>arr[i+1]) ||
               (arr[i]<arr[i-1] && arr[i]<arr[i+1]))
                return 3;
        }
        return 0;
    }
}