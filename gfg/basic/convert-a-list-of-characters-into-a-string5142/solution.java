class Solution {
    public String charToStr(String[] arr) {
        StringBuilder ans=new StringBuilder();

        for(String x:arr)
            ans.append(x);

        return ans.toString();
    }
}