
class Solution {
    public int countOfElements(int x, List<Integer> arr) {
        // code here
        int c=0;
        for(int y:arr){
            if(y<=x) c++;
        }
    return c;
    }
}