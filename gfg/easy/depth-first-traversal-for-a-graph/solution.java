class Solution {
    void dfs(ArrayList<ArrayList<Integer>> adj,ArrayList<Integer> al,int[] vis,int st){
        if(vis[st]==1) return;
        vis[st]=1;
        al.add(st);
        for(int i=0;i<adj.get(st).size();i++){
            int v=adj.get(st).get(i);
            if(vis[v]==0){
                dfs(adj,al,vis,v);
            }
        }
    }
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj){
        ArrayList<Integer> al=new ArrayList<>();
        int[] vis=new int[adj.size()];
        dfs(adj,al,vis,0);
        return al;
    }
}