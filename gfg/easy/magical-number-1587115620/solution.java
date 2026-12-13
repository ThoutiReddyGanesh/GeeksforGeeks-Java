class Solution {
    public int findMagicalNumber(int[] arr) {
        // code here
        int nums[]=new int[arr.length-1];
        for(int i=0;i<arr.length;i++){
          if(arr[i]==i) return arr[i];
        }
    return -1;
    }
}