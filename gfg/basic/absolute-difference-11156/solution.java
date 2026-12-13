class Solution {

    int[] getDigitDiff1AndLessK(int[] arr, int k) {
        // code here
        ArrayList<Integer> al=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(arr[i]<k && arr[i]>=10){
                int temp=arr[i];
                boolean flag=true;
                while(temp>=10){
                    int a=temp%10;
                    temp=temp/10;
                    int b=temp%10;
                    if(Math.abs(a-b)!=1){
                        flag=false;
                        break;
                    }
                }
                if(flag) al.add(arr[i]);
            }
        }
        int nums[]=new int[al.size()];
        for(int i=0;i<al.size();i++){
            nums[i]=al.get(i);
        }
        return nums;
    }
}
