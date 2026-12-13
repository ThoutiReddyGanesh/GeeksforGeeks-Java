class Solution {
    public ArrayList<Integer> getTriangle(int[] arr) {
        ArrayList<Integer> ans=new ArrayList<>();
        fun(arr,ans);
        return ans;
    }
    void fun(int[] arr,ArrayList<Integer> ans) {
        if(arr.length==1){
            ans.add(arr[0]);
            return;
        }
        int a[]=new int[arr.length-1];
        for(int i=0;i<a.length;i++){
            a[i]=arr[i]+arr[i+1];
        }
        fun(a,ans);
        for(int i=0;i<arr.length;i++){
            ans.add(arr[i]);
        }
    }
}