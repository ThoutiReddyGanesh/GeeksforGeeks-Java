class Solution {
    public int minValueToBalance(List<Integer> arr) {
        // code here
        int sum=0;
        int dum=0;
        for(int i=0;i<arr.size()/2;i++) sum=sum+arr.get(i);
        for(int i=arr.size()/2;i<arr.size();i++) dum=dum+arr.get(i);
        if(sum==dum) return 0;
        else if(sum>dum) return sum-dum;
        else if(sum<dum) return dum-sum;
    return 0;
    
    }
};