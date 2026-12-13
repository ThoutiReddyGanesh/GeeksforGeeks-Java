class Solution {
    public boolean isStringExist(String s, String[] arr) {
        // code here
        for(int i=0;i<arr.length;i++){
            if(arr[i].length()!=s.length()) continue;

            int c=0;
            for(int j=0;j<s.length();j++){
                if(s.charAt(j)!=arr[i].charAt(j)){
                    c++;
                }
            }

            if(c==1) return true;
        }
        return false;
    }
}