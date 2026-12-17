class Solution {
    public int rightmostNonZeroDigit(int[] arr) {
        // code here
        long p=1;

        for(int i=0;i<arr.length;i++){
            p=p*arr[i];
        }

        while(p>0){
            int d=(int)(p%10);
            if(d!=0) return d;
            p=p/10;
        }

        return -1;
    }
}