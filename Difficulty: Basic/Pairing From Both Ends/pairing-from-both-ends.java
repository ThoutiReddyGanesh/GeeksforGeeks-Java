class Solution {
    public ArrayList<ArrayList<Integer>> arrayOfPairs(int[] arr) {
        // code here
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        int i=0,j=arr.length-1;
        while(i<=j){
            ArrayList<Integer> al=new ArrayList<>();
            al.add(arr[i]);
            al.add(arr[j]);
            ans.add(al);
            i++;
            j--;
        }
        return ans;
    }
}