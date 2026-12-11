class Solution {
    public String modify(String s) {
        // code here
        char[] a=s.toCharArray();
        String ans="aeiouAEIOU";
        int i=0;
        int j=a.length-1;
        while(i<j){
            if(ans.indexOf(a[i])!=-1)
                if(ans.indexOf(a[j])!=-1){
                    char temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                    i++;
                    j--;
                }
                else{
                    j--;
                }
            else{
                i++;
            }
        }

        return s=new String(a);
    }
}