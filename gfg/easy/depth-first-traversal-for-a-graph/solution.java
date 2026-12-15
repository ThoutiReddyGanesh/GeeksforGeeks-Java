class Solution {
    void dfs2(ArrayList<ArrayList<Integer>> adj,ArrayList<Integer> al,boolean vis[],int st){
        if(vis[st]) return;
        vis[st]=true;
        al.add(st);
        for(int i:adj.get(st)){
            if(!vis[i])
                dfs2(adj,al,vis,i);
        }
    }
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> al=new ArrayList<>();
        if(adj.size()==0) return al;
        boolean vis[]=new boolean[adj.size()];
        dfs2(adj,al,vis,0);
        return al;
    }
}