class Solution {
    public ArrayList<Integer> findDuplicates(int[] arr) {
        // code here
        ArrayList<Integer> al=new ArrayList<>();
        HashSet<Integer> hs=new HashSet<>();
        for(int x:arr){
            if(!hs.contains(x))
                hs.add(x);
                else
                al.add(x);
        }
        return al;
    }
}