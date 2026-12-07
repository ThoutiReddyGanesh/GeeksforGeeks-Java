class Solution {
    public ArrayList<Integer> querySum(int[] arr, int[][] queries) {
        ArrayList<Integer> al=new ArrayList<>();
        int pre[]=new int[arr.length+1];
        int sum=0;
        for(int i=0;i<arr.length;i++) {
            sum+=arr[i];
            pre[i+1]=sum;
        }
        for(int i=0;i<queries.length;i++) {
            int st=queries[i][0];
            int end=queries[i][1];
            int q_sum=pre[end]-pre[st-1];
            al.add(q_sum);
        }
        return al;
    }
}