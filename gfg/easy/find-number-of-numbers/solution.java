class Solution {
    public static int countDigitK(int k, int arr[]) {
        // code here

        int c=0;

        for(int i=0;i<arr.length;i++){
            int n=arr[i];

            while(n>0){
                if(n%10==k) c++;
                n=n/10;
            }
        }
        return c;
    }
}
