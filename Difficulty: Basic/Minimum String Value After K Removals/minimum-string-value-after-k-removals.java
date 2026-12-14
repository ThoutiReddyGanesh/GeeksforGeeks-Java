
class Solution {
    int minValue(String s,int k){
        int a[]=new int[26];
        for(int i=0;i<s.length();i++)
            a[s.charAt(i)-'a']++;
        while(k>0){
            int ind=0;
            for(int i=1;i<26;i++){
                if(a[i]>a[ind]) ind=i;
            }
            if(a[ind]==0) break;
            a[ind]--;
            k--;
        }
        int ans=0;
        for(int i=0;i<26;i++)
            ans+=a[i]*a[i];
        return ans;
    }
}
