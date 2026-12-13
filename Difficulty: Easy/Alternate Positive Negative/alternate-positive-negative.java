class Solution{
    void rearrange(int[] arr){
        ArrayList<Integer> p=new ArrayList<>();
        ArrayList<Integer> n=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(arr[i]>=0)p.add(arr[i]);
            else n.add(arr[i]);
        }
        int i=0,j=0,k=0;
        while(i<p.size()&&j<n.size()){
            arr[k++]=p.get(i++);
            arr[k++]=n.get(j++);
        }
        while(i<p.size())arr[k++]=p.get(i++);
        while(j<n.size())arr[k++]=n.get(j++);
    }
}