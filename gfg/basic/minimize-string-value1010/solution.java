class Solution {
    int minValue(String s, int k) {
        // code here
        int a[]=new int[26];

        for(int i=0;i<s.length();i++){
            a[s.charAt(i)-'a']++;
        }

        while(k>0){
            int max=0;
            int ind=-1;

            for(int i=0;i<26;i++){
                if(a[i]>max){
                    max=a[i];
                    ind=i;
                }
            }

            if(ind==-1) break;

            a[ind]--;
            k--;
        }

        int ans=0;
        for(int i=0;i<26;i++){
            ans+=a[i]*a[i];
        }

        return ans;
    }
}