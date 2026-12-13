class Solution {
    public int findMaxOddSum(int[] arr) {
            int sum=0,min=Integer.MAX_VALUE,max=Integer.MIN_VALUE;
            for(int x:arr){
                if(x>0) sum+=x;
                if(x%2!=0){
                    if(x>0) min=Math.min(min,x);
                    else max=Math.max(max,x);
                }
            }
            if(sum%2!=0) return sum;
            if(min==Integer.MAX_VALUE && max==Integer.MIN_VALUE) return -1;
            if(min==Integer.MAX_VALUE) return sum+max;
            if(max==Integer.MIN_VALUE) return sum-min;
            return Math.max(sum-min,sum+max);
        }
    }