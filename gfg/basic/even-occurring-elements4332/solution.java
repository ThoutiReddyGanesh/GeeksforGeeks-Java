import java.util.*;

class Solution {
    public ArrayList<Integer> findEvenOccurrences(int[] arr) {
        LinkedHashMap<Integer,Integer> hm=new LinkedHashMap<>();
        ArrayList<Integer> al=new ArrayList<>();
        for(int x:arr)hm.put(x,hm.getOrDefault(x,0)+1);
        for(int x:hm.keySet()){
            if(hm.get(x)%2==0)al.add(x);
        }
        if(al.size()==0)al.add(-1);
        return al;
    }
}