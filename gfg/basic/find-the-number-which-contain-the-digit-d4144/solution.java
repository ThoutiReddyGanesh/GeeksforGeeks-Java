class Solution {
    public List<Integer> findNumbers(int n, int d) {
        // code here
        ArrayList<Integer> ans=new ArrayList<>();
        String b=String.valueOf(d);
        for(int i=0;i<=n;i++){
            String a=String.valueOf(i);
            if(a.contains(b))
                ans.add(i);
        }
        return ans;
    }
}