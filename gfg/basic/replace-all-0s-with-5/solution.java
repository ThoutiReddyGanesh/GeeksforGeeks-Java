class Solution {
    public int convertFive(int n) {
        // code here
        if(n==0) return 5;
        int rev=0;
        while(n!=0){
            int rem=n%10;
            if(rem!=0){
                rev=rev*10+rem;
                n=n/10;
            }
            else{
                rev=rev*10+5;
                n=n/10;
            }
        }
        int inv=0;
        while(rev!=0){
            int rem=rev%10;
                inv=inv*10+rem;
                rev=rev/10;
        }
    return inv;
    }
}