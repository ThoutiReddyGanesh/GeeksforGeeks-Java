class Solution {
    String transformString(String s) {
        // code here
        HashMap<Character,Character> hm=new HashMap<>();
        for(int i=0;i<26;i++){
            hm.put((char)('a'+i),(char)('z'-i));
            hm.put((char)('A'+i),(char)('Z'-i));
        }
        String ans="";
        for(int i=0;i<s.length();i++){
            ans+=hm.get(s.charAt(i));
        }
        return ans;
    }
}        
       