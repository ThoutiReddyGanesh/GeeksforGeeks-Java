class Solution {
    public static boolean isPalinArray(int[] arr) {
        // code here.

        for(int i=0;i<arr.length;i++){
            int temp=arr[i];
            int n=temp;
            int rev=0;
            while(n!=0){
                int rem=n%10;
                rev=rev*10+rem;
                n=n/10;
            }
                if(rev!=temp)  return false;
        }
    return true;

    }
}