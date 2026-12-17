class Solution {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        int indegree[]=new int[adj.size()];
      for(int i=0;i<adj.size();i++){
          for(int j=0;j<adj.get(i).size();j++){
              int v=adj.get(i).get(j);
              indegree[v]++; 
            }
        }
            Queue<Integer> q=new LinkedList<>();
            for(int i=0;i<adj.size();i++){
                if(indegree[i]==0) q.add(i);
            }
            
        ArrayList<Integer> al=new ArrayList<>();
        while(!q.isEmpty()){
            int cur=q.poll();
            al.add(cur);
            for(int i=0;i<adj.get(cur).size();i++){
                int a=adj.get(cur).get(i);
                 indegree[a]--;
                if(indegree[a]==0){
                    q.add(a);
            }
        }
        }
    return al;
    
    }
}
          
     