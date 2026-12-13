class Solution {
    public int findMaxProduct(int[] arr, int k) {
        // code here
        long pro=1;
        for(int i=0;i<k;i++){
            pro=pro*arr[i];
        }

        long max=pro;

        for(int i=k;i<arr.length;i++){
            pro=pro/arr[i-k];
            pro=pro*arr[i];

            if(pro>max) max=pro;
        }

        return (int)max;
    }
}
