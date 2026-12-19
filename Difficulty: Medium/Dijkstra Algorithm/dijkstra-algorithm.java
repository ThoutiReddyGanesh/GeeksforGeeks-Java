class Solution {
    public ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                       int src) {
        // code here
        ArrayList<Integer> dis=new ArrayList<>();
        
        for(int i=0;i<adj.size();i++) {
            dis.add(Integer.MAX_VALUE);
        }
        dis.set(src,0);
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->(a[1]-b[1]));
        pq.add(new int[]{src,0});
        while(!pq.isEmpty()){
            int arr[]=pq.poll();
            int cur_node=arr[0];
            int cur_dis=arr[1];
            if(cur_dis>dis.get(cur_node)) continue;
            for(ArrayList<Integer> al:adj.get(cur_node)){
                int adj_node=al.get(0);
                int adj_dis=al.get(1);
                if(cur_dis+adj_dis<dis.get(adj_node)){
                   dis.set(adj_node,cur_dis+adj_dis);
                   pq.add(new int[]{adj_node,cur_dis+adj_dis});
            }
        }
    }
    return dis;
    }
}