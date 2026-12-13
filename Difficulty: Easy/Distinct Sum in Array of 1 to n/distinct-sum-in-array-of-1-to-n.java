class Solution {
    public int sumOfDistinct(int[] arr) {
        // code here
        HashSet<Integer> hs=new HashSet<>();
        int sum=0;
        for(int i=0;i<arr.length;i++){
            if(hs.add(arr[i])){
                sum+=arr[i];
            }
        }
        return sum;
    }
}