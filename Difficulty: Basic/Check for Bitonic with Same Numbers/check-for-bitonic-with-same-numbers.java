class Solution {
    public boolean isPerfect(int[] arr) {
        // code here
        int i=1;
        while(i<arr.length && arr[i]>arr[i-1]) i++;
        while(i<arr.length && arr[i]==arr[i-1]) i++;
        while(i<arr.length && arr[i]<arr[i-1]) i++;
        return i==arr.length;
    }
}