class Solution {
    public String arrangeString(String s) {
        // code here.
        StringBuilder sb=new StringBuilder();
        int sum=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(Character.isDigit(c))
                sum+=c-'0';
            else
                sb.append(c);
        }
        char arr[]=sb.toString().toCharArray();
        Arrays.sort(arr);
        if(sum==0) return new String(arr);
        return new String(arr)+sum;
    }
}