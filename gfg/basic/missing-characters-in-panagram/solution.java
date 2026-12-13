class Solution {
    public static String missingPanagram(String s) {
        // code here
        HashSet<Character> hs=new HashSet<>();
        for(char c='a';c<='z';c++) hs.add(c);

        for(int i=0;i<s.length();i++){
            char c=Character.toLowerCase(s.charAt(i));
            hs.remove(c);
        }

        String ans="";
        for(char c='a';c<='z';c++){
            if(hs.contains(c)) ans+=c;
        }

        if(ans.length()==0) return "-1";
        return ans;
    }
}