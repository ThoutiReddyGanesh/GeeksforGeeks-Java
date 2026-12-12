class Solution {
    public String reverseWords(String s) {
        // Code here
        String[] arr=s.split("\\.");
        String ans="";

        for(int i=arr.length-1;i>=0;i--){
            if(!arr[i].equals("")){
                if(!ans.equals(""))
                    ans+=".";
                ans+=arr[i];
            }
        }
        return ans;
    }
}  
    