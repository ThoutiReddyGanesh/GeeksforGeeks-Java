class Solution {
    public int getLPSLength(String s) {
        // code here
        int lps[]=new int[s.length()];
        int i=1;
        int j=0;
        while(i<s.length()){
            if(s.charAt(i)==s.charAt(j)){
                j++;
                lps[i]=j;
                i++;
            }
            else{
                if(j==0){
                    i++;
                }
                else{
                    j=lps[j-1];
                }
            }
            }
        return lps[lps.length-1];
    }
        }