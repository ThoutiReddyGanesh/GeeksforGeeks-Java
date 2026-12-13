class Solution {
    public String maxZero(ArrayList<String> arr) {
        int max=0;
        String ans="-1";

        for(int i=0;i<arr.size();i++){
            String s=arr.get(i);
            int c=0;

            for(int j=0;j<s.length();j++){
                int d=s.charAt(j)-'0';
                if(d==0){
                    c++;
                }
            }

            if(c>max){
                max=c;
                ans=s;
            }
            else if(c==max && c>0){
                if(s.length()>ans.length() || 
                  (s.length()==ans.length() && s.compareTo(ans)>0)){
                    ans=s;
                }
            }
        }
        return ans;
    }
}