class Solution {
    public static boolean isPalinArray(int[] arr) {
        // code here.
        ArrayList <Integer> al=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            int temp=arr[i];
            int n=temp;
            int rev=0;
            while(n!=0){
                int rem=n%10;
                rev=rev*10+rem;
                n=n/10;
            }
                if(rev==temp) al.add(1);
                else al.add(0);
                
            
        }
        int pro=1;
        for(int x:al) pro=pro*x;
        if(pro==0) return false;
    return true;

    }
}