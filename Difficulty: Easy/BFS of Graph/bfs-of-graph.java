class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        ArrayList<Integer> al=new ArrayList<>();
        boolean vis[]=new boolean[adj.size()];
        Queue<Integer> q=new LinkedList<>();
        q.add(0);
        while(!q.isEmpty()){
            int st=q.poll();
            if(vis[st]) continue;
            vis[st]=true;
            al.add(st);
            for(int i:adj.get(st)){
                if(!vis[i]) q.add(i);
            }
        }
    return al;
    }
}