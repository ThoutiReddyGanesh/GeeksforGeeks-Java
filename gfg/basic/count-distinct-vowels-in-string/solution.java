class Solution {
    public int countVowels(String s) {
        // code here
        HashSet<Character> hs=new HashSet<>();

        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);

            if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u'){
                hs.add(c);
            }
        }

        return hs.size();
    }
}