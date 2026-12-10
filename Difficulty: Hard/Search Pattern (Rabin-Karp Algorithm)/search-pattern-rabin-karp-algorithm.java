class Solution {
    public ArrayList<Integer> rabinKarp(String s, String p) {
        // Code here
    ArrayList<Integer> al=new ArrayList<>();
    long base=26;
    long power=1;
    long s_hash=0;
    long p_hash=0;
    
    for(int i=0;i<p.length()-1;i++){
        power=power*base;
    }
    for(int i=0;i<p.length();i++){
        s_hash=(s_hash*base)+s.charAt(i);
        p_hash=(p_hash*base)+p.charAt(i);
    }
    int i=0;
    for(i=0;i<s.length()-p.length();i++){
        if(s_hash==p_hash){
            if(s.substring(i,i+p.length()).equals(p))
            al.add(i);
        }
        s_hash=((s_hash-(power*s.charAt(i)))*base)+s.charAt(i+p.length());
    }
     if(s_hash==p_hash){
            if(s.substring(i,i+p.length()).equals(p))
            al.add(i);
     }
    return al;
    }
}