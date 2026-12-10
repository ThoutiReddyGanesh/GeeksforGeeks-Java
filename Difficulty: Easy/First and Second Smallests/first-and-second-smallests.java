class Solution {
    public ArrayList<Integer> minAnd2ndMin(int[] arr) {
        ArrayList<Integer> al=new ArrayList<>();
        Arrays.sort(arr);

        al.add(arr[0]);

        for(int i=1;i<arr.length;i++){
            if(arr[i]!=arr[0]){
                al.add(arr[i]);
                return al;
            }
        }
        al.clear();
        al.add(-1);
        return al;
    }
}