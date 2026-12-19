class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        int ans=0;
        boolean vis[]=new boolean[adj.size()];
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->(a[1]-b[1]));
        pq.add(new int[]{0,0});
        while(!pq.isEmpty()){
            int arr[]=pq.poll();
            int cur_node=arr[0];
            int cur_dis=arr[1];
            if(vis[cur_node]) continue;
            vis[cur_node]=true;
            ans+=cur_dis;
            for(ArrayList<Integer> al:adj.get(cur_node)){
                int adj_node=al.get(0);
                int adj_dis=al.get(1);
                if(!vis[adj_node])
                   pq.add(new int[]{adj_node,adj_dis});
            }
        }
    return ans;
    }
}