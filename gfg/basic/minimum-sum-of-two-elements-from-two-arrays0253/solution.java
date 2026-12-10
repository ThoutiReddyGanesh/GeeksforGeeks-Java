class Solution{
    public int minSum(int[] a,int[] b){
        int min=Integer.MAX_VALUE;
        int secondMin=Integer.MAX_VALUE;
        int idx=0;
        int mix=Integer.MAX_VALUE;
        int secondMix=Integer.MAX_VALUE;
        int box=0;
        for(int i=0;i<a.length;i++){
            if(a[i]<min){
                secondMin=min;
                min=a[i];
                idx=i;
            }
            else if(a[i]<secondMin){
                secondMin=a[i];
            }
        }
        for(int j=0;j<b.length;j++){
            if(b[j]<mix){
                secondMix=mix;
                mix=b[j];
                box=j;
            }
            else if(b[j]<secondMix){
                secondMix=b[j];
            }
        }
        if(idx!=box)return min+mix;
        return Math.min(min+secondMix,secondMin+mix);
    }
}