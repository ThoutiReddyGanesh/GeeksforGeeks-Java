class Solution {
    int isSame(String s) {
        char[] a=s.toCharArray();
        String ans="";
        String bas="";
        int i=0;

        while(i<a.length){
            if(a[i]>='0' && a[i]<='9')
                ans+=a[i];
            else
                bas+=a[i];

            i++;
        }

        ans=ans.replaceFirst("^0+(?!$)","");

        if(ans.equals(String.valueOf(bas.length())))
            return 1;

        return 0;
    }
}