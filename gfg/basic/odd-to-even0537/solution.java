class Solution {
    public String makeEven(String s) {

        int last=s.length()-1;
        char a[]=s.toCharArray();

        for(int i=0;i<last;i++){
            if(a[i]%2==0 && a[i]<a[last]){
                char t=a[i];
                a[i]=a[last];
                a[last]=t;
                return new String(a);
            }
        }

        for(int i=last-1;i>=0;i--){
            if(a[i]%2==0){
                char t=a[i];
                a[i]=a[last];
                a[last]=t;
                return new String(a);
            }
        }

        return s;
    }
}