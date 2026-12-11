class Solution {
    public boolean isProductEven(ArrayList<Integer> arr) {
        // code here.
        int sum=1;
        for(int i=0;i<arr.size();i++){
            sum*=arr.get(i);
        }
        if(sum%2==0) return true;;
    return false;
    }
}