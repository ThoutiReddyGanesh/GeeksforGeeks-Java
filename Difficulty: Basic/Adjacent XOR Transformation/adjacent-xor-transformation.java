class Solution {
    public ArrayList<Integer> xorArray(int[] arr) {
        // code here
        ArrayList<Integer> al=new ArrayList<>();
        for(int i=0;i<arr.length-1;i++){
            int s=arr[i]^arr[i+1];
            al.add(s);
        }
        al.add(arr[arr.length-1]);
    return al;
    }
}