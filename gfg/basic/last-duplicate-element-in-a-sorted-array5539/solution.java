class Solution{
    public int[] dupLastIndex(int[] arr){
        int i=arr.length-1;
        while(i>0){
            int j=i-1;
            while(j>=0){
                if(arr[i]==arr[j]) return new int[]{i,arr[i]};
                j--;
            }
            i--;
        }
        return new int[]{-1,-1};
    }
}