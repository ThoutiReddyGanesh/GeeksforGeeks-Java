class Solution {
    public ArrayList<ArrayList<Integer>> mergeOverlap(int[][] arr) {
        // Code here
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        Arrays.sort(arr,(a,b)->Integer.compare(a[0],b[0]));
        int start=arr[0][0];
        int end=arr[0][1];
        for(int i=1;i<arr.length;i++){
            int st=arr[i][0];
            int en=arr[i][1];
            if(st<=end){
                if(en>=end) end=en;
            }
            else{
                ArrayList<Integer> al=new ArrayList<>();
                al.add(start);
                al.add(end);
                ans.add(al);
                start=st;
                end=en;
            }
        }
        ArrayList<Integer> al=new ArrayList<>();
        al.add(start);
        al.add(end);
        ans.add(al);
    return ans;
    }
}