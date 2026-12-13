class Solution {
    int minDist(int arr[],int x,int y) {
        int i=0,j=1;
        int min=Integer.MAX_VALUE;

        while(i<arr.length&&j<arr.length){
            if((arr[i]==x&&arr[j]==y)||(arr[i]==y&&arr[j]==x)){
                min=Math.min(min,j-i);
                i++;
                j=i+1;
            }
            else if(arr[i]==x||arr[i]==y){
                j++;
            }
            else{
                i++;
                j=i+1;
            }
        }
        if(min==Integer.MAX_VALUE)return -1;
        return min;
    }
}