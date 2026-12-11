class Solution {
    static String delAlternate(String s) {
        // code here
        String ans="";
        char arr[]=s.toCharArray();
        for(int i=0;i<arr.length;i++){
            if(i%2==0) ans+=arr[i];
        }
    return ans;
    }
}