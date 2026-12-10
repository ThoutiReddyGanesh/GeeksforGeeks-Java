class Solution {
    public int product(int arr[]) {
        // code here
        long prod=1;
        for(int i=0;i<arr.length;i++){
            prod=(prod*arr[i])%1000000007;
        }
    return (int)prod;
    }
}