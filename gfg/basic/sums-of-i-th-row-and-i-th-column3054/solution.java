class Solution{
    public boolean sumOfRowCol(int[][] mat){
        int sum=0;
        int dum=0;
        int arr=mat.length;
        if(mat[0].length<arr) arr=mat[0].length;
        for(int i=0;i<arr;i++){
            sum=0;
            dum=0;
            for(int j=0;j<mat[0].length;j++){
                sum+=mat[i][j];
            }
            for(int j=0;j<mat.length;j++){
                dum+=mat[j][i];
            }
            if(sum!=dum) return false;
        }
        return true;
    }
}