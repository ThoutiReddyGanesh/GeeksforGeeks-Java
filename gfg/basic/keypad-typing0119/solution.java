class Solution {
    public String printNumber(String s) {
        String ans="";
        String arr[]={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        for(int i=0;i<s.length();i++){
            for(int j=0;j<arr.length;j++){
                if(arr[j].indexOf(s.charAt(i))!=-1){
                    ans+=j;
                    break;
                }
            }
        }
        return ans;
    }
}