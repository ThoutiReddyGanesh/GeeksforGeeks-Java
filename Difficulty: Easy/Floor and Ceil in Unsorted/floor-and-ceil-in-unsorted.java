class Solution {
    public int[] getFloorAndCeil(int x, int[] arr) {
        // code here
        int f=-1,c=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<=x && arr[i]>f) f=arr[i];
            if(arr[i]>=x && (c==-1 || arr[i]<c)) c=arr[i];
        }
        return new int[]{f,c};
    }
}
