class Solution {
    public String shortestPath(String s) {
        int n=0,south=0,e=0,w=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='N') n++;
            else if(s.charAt(i)=='S') south++;
            else if(s.charAt(i)=='E') e++;
            else w++;
        }

        int a=Math.min(n,south);
        n-=a;
        south-=a;

        int b=Math.min(e,w);
        e-=b;
        w-=b;

        StringBuilder ans=new StringBuilder();
        for(int i=0;i<e;i++) ans.append('E');
        for(int i=0;i<n;i++) ans.append('N');
        for(int i=0;i<south;i++) ans.append('S');
        for(int i=0;i<w;i++) ans.append('W');

        return ans.toString();
    }
}