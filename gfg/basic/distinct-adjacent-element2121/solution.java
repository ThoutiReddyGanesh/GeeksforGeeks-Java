class Solution {
    boolean distinctAdjacent(int[] arr) {
        int max=Integer.MIN_VALUE;
        if(arr.length==1) return true;
       HashMap<Integer,Integer> hm=new HashMap<>();
       for(int x:arr) hm.put(x,hm.getOrDefault(x,0)+1);
       for(int x:hm.keySet()) max=Math.max(max,hm.get(x));
       if(max>(arr.length+1)/2)
            return false;
        return true;
    }
}