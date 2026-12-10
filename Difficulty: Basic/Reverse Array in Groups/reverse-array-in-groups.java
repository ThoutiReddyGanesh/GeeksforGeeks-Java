class Solution {
    public void reverseInGroups(int[] arr, int k) {
        int i=0;
        int j=k-1;
        while(i<arr.length){
            int l=i;
            int m=j;
            if(m>=arr.length)
                m=arr.length-1;
            while(l<m){
                int temp=arr[l];
                arr[l]=arr[m];
                arr[m]=temp;
                l++;
                m--;
            }
            if(arr.length-j-1<k){
                i=j+1;
                j=arr.length-1;
            }
            else{
                i=i+k;
                j=j+k;
            }
        }
    }
}