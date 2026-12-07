class Solution {
    public ArrayList<Integer> querySum(int[] arr, int[][] queries) {
        ArrayList<Integer> al=new ArrayList<>();
        int pre[]=new int[arr.length+1];
        int sum=0;
        for(int i=0;i<arr.length;i++) {
            sum+=arr[i];
            pre[i]=sum;
        }
        for(int i=0;i<queries.length;i++) {
            int st=queries[i][0];
            int end=queries[i][1];
            if(st==1)
                al.add(pre[end-1]);
            else {
                int q_sum=pre[end-1]-pre[st-2];
                al.add(q_sum);
            }
        }
        return al;
    }
}