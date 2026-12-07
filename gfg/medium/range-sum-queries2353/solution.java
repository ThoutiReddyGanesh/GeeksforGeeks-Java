class Solution {
    public ArrayList<Integer> rangeSumQueries(int[] arr, int[][] q) {
        // code here
        ArrayList<Integer> al=new ArrayList<>();
        int pref[]=new int[arr.length+1];
        int pref_sum=0;
        for(int i=0;i<arr.length;i++){
            pref_sum+=arr[i];
            pref[i+1]=pref_sum;
        }
        for(int i=0;i<q.length;i++){
            int t=q[i][0];
            if(t==1){
                int st=q[i][1];
                int end=q[i][2];
                int final_sum=pref[end+1]-pref[st];
                al.add(final_sum);
            }
            else{
                int idx=q[i][1];
                int val=q[i][2];
                int diff=val-arr[idx];
                arr[idx]=val;
                for(int j=idx+1;j<pref.length;j++) pref[j]+=diff;
                }
            }
    return al;
    }
}
