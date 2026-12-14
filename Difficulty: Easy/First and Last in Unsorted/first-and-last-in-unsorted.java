class Solution {
    public ArrayList<Integer> findIndex(int[] arr,int key) {
        ArrayList<Integer> al=new ArrayList<>();
        int i=0;
        int j=arr.length-1;
        int x=-1;
        int y=-1;
        while(i<arr.length){
            if(arr[i]==key){
                x=i;
                break;
            }
            i++;
        }
        while(j>=0){
            if(arr[j]==key){
                y=j;
                break;
            }
            j--;
        }
        al.add(x);
        al.add(y);
        return al;
    }
}