class Solution {
    public int orangesRot(int[][] mat) {
        // code here
      Queue<int []> q=new LinkedList<>();
      int fresh=0;
      int min=0;
      for(int i=0;i<mat.length;i++){
          for(int j=0;j<mat[0].length;j++){
              if(mat[i][j]==2) q.add(new int []{i,j});
              else if(mat[i][j]==1) fresh++;
          }
      }
      if(fresh==0) return 0;
      if(q.isEmpty()) return -1;
      int dir[][]={{1,0},{-1,0},{0,1},{0,-1}};
      while(!q.isEmpty()){
          int n=q.size();
          for(int i=0;i<n;i++){
              int cur[]=q.poll();
              for(int arr[]:dir){
                  int x=cur[0]+arr[0];
                  int y=cur[1]+arr[1];
                  if(x>=0 && y>=0 && x<mat.length && y<mat[0].length && mat[x][y]==1){
                      mat[x][y]=2;
                      fresh--;
                      q.add(new int[]{x,y});
                  }
              }
              
          }
          min++;
          
      }
      if(fresh>0) return -1;
      return min-1;
    }
}