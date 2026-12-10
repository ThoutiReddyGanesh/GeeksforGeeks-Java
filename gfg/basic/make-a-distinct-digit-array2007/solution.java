class Solution {
    public ArrayList<Integer> distDigit(int[] arr) {
        HashSet<Integer> hs=new HashSet<>();
        ArrayList<Integer> al=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            int temp=arr[i];
            if(temp==0) hs.add(0);
            while(temp!=0){
                int rem=temp%10;
                hs.add(rem);
                temp=temp/10;
            }
        }
        al.addAll(hs);
        Collections.sort(al);
        return al;
    }
}