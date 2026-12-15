class Solution {
    public String removeDuplicates(String s) {
        // code here
        StringBuilder sb=new StringBuilder(s);
        int i=0;
        while(i<sb.length()-1){
            if(sb.charAt(i)==sb.charAt(i+1)){
                sb.deleteCharAt(i);
            }
            else{
            i++;
        }
        }
    return sb.toString();
    }
}