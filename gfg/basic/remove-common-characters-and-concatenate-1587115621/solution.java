class Solution {
    public static String concatenatedString(String s1,String s2) {
        StringBuilder sb=new StringBuilder();
        int i=0;
        while(i<s1.length()){
            if(s2.indexOf(s1.charAt(i))==-1) sb.append(s1.charAt(i));
            i++;
        }
        int j=0;
        while(j<s2.length()){
            if(s1.indexOf(s2.charAt(j))==-1) sb.append(s2.charAt(j));
            j++;
        }
        if(sb.length()==0)return "-1";
        return sb.toString();
    }
}