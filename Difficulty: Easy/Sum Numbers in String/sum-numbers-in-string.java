class Solution {
    public int findSum(String s) {
        int sum=0;
        String a="";
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                a+=s.charAt(i);
            }
            else{
                if(!a.equals("")){
                    sum+=Integer.parseInt(a);
                    a="";
                }
            }
        }
        if(!a.equals(""))
            sum+=Integer.parseInt(a);
        return sum;
    }
}