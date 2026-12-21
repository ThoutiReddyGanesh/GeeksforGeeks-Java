class Solution {
    static int parent[];
    static int find(int x){
        if(x!=parent[x]){
        parent[x]=find(parent[x]);}
        return parent[x];
    }
    static boolean union(int x,int y){
        int rootx=find(x);
        int rooty=find(y);
        if(rootx!=rooty) {
            parent[rootx]=rooty; return true;
        }
        return false;
        
    }
    static int kruskalsMST(int v, int[][] edges) {
        // code here
        parent=new int[v];
        for(int i=0;i<v;i++) parent[i]=i;
        int minwt=0;
        int c=0;
        Arrays.sort(edges,(a,b)->(a[2]-b[2]));
        for(int arr[]:edges){
            int x=arr[0];
            int y=arr[1];
            int w=arr[2];
        if(union(x,y)){
            minwt+=w;
            c++;
        }
        if(c==v-1) return minwt;
    }
        return minwt;
    }
}

