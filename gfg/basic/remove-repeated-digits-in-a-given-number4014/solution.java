class Solution {
    public long modify(long N) {
        // code here
        char[] arr=String.valueOf(N).toCharArray();
        String ans="";
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]!=arr[i+1])
                ans+=arr[i];
        }
        ans+=arr[arr.length-1];
     return Long.parseLong(ans);
    }
}    
