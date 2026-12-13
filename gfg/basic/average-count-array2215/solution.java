class Solution {
    public int[] countArray(int[] arr, int x) {
        int nums[]=new int[arr.length];
        HashMap<Integer,Integer> hm=new HashMap<>();

        for(int i=0;i<arr.length;i++){
            hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
        }

        for(int i=0;i<arr.length;i++){
            int avg=(arr[i]+x)/2;
            nums[i]=hm.getOrDefault(avg,0);
        }

        return nums;
    }
}
