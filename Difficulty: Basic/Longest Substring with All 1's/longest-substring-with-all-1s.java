class Solution {
    public int longestSubstring(String s) {
        // code here
        char[] arr=s.toCharArray();
        int i=0,j=0,max=0;
        while(j<arr.length){
            if(arr[j]=='0')
                i=j+1;
            max=Math.max(max,j-i+1);
            j++;
        }
        return max;
    }
}      