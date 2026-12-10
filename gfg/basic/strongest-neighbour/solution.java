class Solution {
    public ArrayList<Integer> maxAdj(int[] arr) {
        // code here
         ArrayList<Integer> al=new ArrayList<>();
        int max=0;
        for(int i=0;i<arr.length-1;i++){
            max=Math.max(arr[i],arr[i+1]);
            al.add(max);
        }
    return al;
    }
};