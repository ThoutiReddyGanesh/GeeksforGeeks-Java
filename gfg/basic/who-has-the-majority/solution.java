class Solution {
    public int moreFrequent(List<Integer> arr, int x, int y) {
        // code here
        int c=0;
        int d=0;
        for(int i=0;i<arr.size();i++){
           if(arr.get(i)==x) c++;
           if(arr.get(i)==y) d++;
            }
            if(c>d) return x;
            else if(c<d) return y;
            if(c==d){
                if(x>y) return y;
                return x;  }
           return 0; 
    }
}