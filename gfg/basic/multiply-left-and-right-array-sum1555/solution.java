class Solution {
    public int multiply(int[] arr) {
        // code here
        int sum=0;
        int dum=0;
        for(int i=0;i<arr.length/2;i++) sum=sum+arr[i];
    
        for(int i=arr.length/2;i<arr.length;i++) dum=dum+arr[i];
               
    return sum*dum;
    }
}