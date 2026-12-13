class Solution {
    public int minTime(int[] a, int[] b) {
        // code here
        int x=0,y=0;
        for(int i=0;i<a.length;i++){
            if(i%2==0){
                x+=a[i];
                y+=b[i];
            }
            else{
                x+=b[i];
                y+=a[i];
            }
        }
        return Math.min(x,y);
    }
}