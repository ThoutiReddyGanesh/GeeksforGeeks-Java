class Solution {
    public int countElements(int[] arr) {
        int c=1;
        int max=arr[0];

        for(int i=1;i<arr.length;i++){
            if(arr[i]>max){
                c++;
                max=arr[i];
            }
        }
        return c;
    }
}