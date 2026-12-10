class Solution {
    int[] getMoreAndLess(int[] arr, int target) {
        // code here
        int s=0;
        int l=0;
        for(int x:arr){
            if(target>=x) s++;
            if(target<=x) l++;
        }
    return new int []{s,l};
    }
}