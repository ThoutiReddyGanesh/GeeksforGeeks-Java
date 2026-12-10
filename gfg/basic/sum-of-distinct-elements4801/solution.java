class Solution {
    int findSum(int[] arr) {
        // code here
        HashSet<Integer> hs=new HashSet<>();
        int sum=0;
        for(int x:arr){
            hs.add(x);
        }
        for(int x:hs){
           sum+=x;
        }
        return sum;
    }
}