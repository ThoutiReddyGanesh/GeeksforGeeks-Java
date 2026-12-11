class Solution {
    public int specialIntegers(int[] arr) {
        // code here
        int c=0;
        HashSet<Integer> hs=new HashSet<>();
        for(int x:arr) hs.add(x);
        for(int x:hs){
            if(hs.contains(x-1) && hs.contains(x+1)) c++;
        }
        
        return c;
    }
}