class Solution {
    public char maxOccurringChar(String s) {
        // code here
        HashMap<Character,Integer> hm=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            hm.put(c,hm.getOrDefault(c,0)+1);
        }

        char ans='z';
        int max=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(hm.get(c)>max){
                max=hm.get(c);
                ans=c;
            }
            else if(hm.get(c)==max && c<ans)
                ans=c;
        }
    return ans;
    }
}
