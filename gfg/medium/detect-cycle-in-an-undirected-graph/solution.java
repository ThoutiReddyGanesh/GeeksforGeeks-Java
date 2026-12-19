class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
    boolean vis[]=new boolean[adj.size()];
    Queue<int[]> q=new LinkedList<>();
    for(int j=0;j<adj.size();j++){
         if(!vis[j]){
             q.add(new int[]{j,-1});
     while(!q.isEmpty()){
         int arr[]=q.poll();
         int cur_node=arr[0];
         int parent=arr[1];
         vis[cur_node]=true;
         for(int x:adj.get(cur_node)){
             if(!vis[x]){
                 q.add(new int[]{x,cur_node});
             }
             else if(parent!=x) return true;
                }
            }
         }
     }
     return false;
    }
}