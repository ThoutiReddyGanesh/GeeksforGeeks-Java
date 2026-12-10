class Solution {
    public ArrayList<Integer> customSort(int[] arr) {
        // code here
        ArrayList<Integer> al=new ArrayList<>();
         ArrayList<Integer> ans=new ArrayList<>();
            ArrayList<Integer> bl=new ArrayList<>();
        for(int i=0;i<arr.length/2;i++) {
            al.add(arr[i]);
    }
            for(int i=arr.length/2;i<arr.length;i++) {
               ans.add(arr[i]);
    }
    Collections.sort(al);
   Collections.sort(ans, Collections.reverseOrder());
    bl.addAll(al);
    bl.addAll(ans);
    return bl;
    }
}