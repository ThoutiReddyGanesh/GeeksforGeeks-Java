class Solution {
    public String amendSentence(String s) {
        // code here
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(Character.isUpperCase(c))
                sb.append(" ");
            sb.append(Character.toLowerCase(c));
        }
        return sb.toString().trim();
    }
}