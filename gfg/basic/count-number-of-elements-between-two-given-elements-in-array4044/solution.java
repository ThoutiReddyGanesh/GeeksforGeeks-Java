class Solution{
    public int getCount(int[] arr,int x,int y){
        int k=-1;
        int m=-1;
        int a=-1;
        int b=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                if(k==-1) k=i;
                a=i;
            }
            if(arr[i]==y){
                if(m==-1) m=i;
                b=i;
            }
        }
        if(k==-1||m==-1) return -1;
        if(x==y){
            if(k==a) return -1;
            return a-k-1;
        }
        return Math.abs(b-k)-1;
    }
}