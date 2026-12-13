class Solution {
    public ArrayList<Integer> update(int n, int[] updates) {
        int arr[]=new int[n];
        for(int i=0;i<updates.length;i++){
            arr[updates[i]]++;
        }
        for(int i=1;i<n;i++){
            arr[i]+=arr[i-1];
        }
        ArrayList<Integer> al=new ArrayList<>();
        for(int i=0;i<n;i++){
            al.add(arr[i]);
        }
        return al;
    }
}