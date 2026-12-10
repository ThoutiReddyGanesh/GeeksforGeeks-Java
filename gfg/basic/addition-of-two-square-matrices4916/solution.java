class Solution {
    public void addMat(int[][] a, int[][] b) {
        int arr[][]=new int[a.length][a[0].length];
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[0].length;j++){
                arr[i][j]=a[i][j]+b[i][j];
            }
        }
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[0].length;j++){
                a[i][j]=arr[i][j];
            }
        }
    }
}