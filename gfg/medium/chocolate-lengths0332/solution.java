class Solution {
    public int equalLength(int[] arr) {
        int x=arr[0];
        for(int i=1;i<arr.length;i++){
            int y=arr[i];
            while(y!=0){
                int temp=y;
                y=x%y;
                x=temp;
            }
        }
        return x;
    }
}