class Solution {
    public boolean checkIdentical(int a[], int b[]) {
        // code here
        if(a.length!=b.length) return false;
        int i=0;
        int j=0;
        while(i<a.length){
            if(a[i]!=b[j]) return false;
            i++;j++;
        }
    return true;
    }
}