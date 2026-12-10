class Solution {
    public List<Integer> factorialNumbers(List<Integer> arr) {
        ArrayList<Integer> al=new ArrayList<>();
        for(int j=0;j<arr.size();j++){
            int fact=1;
            for(int i=1;i<=arr.get(j);i++){
                fact=fact*i;
                if(fact==arr.get(j)){
                    al.add(arr.get(j));
                    break;
                }
                if(fact>arr.get(j))break;
            }
        }
        return al;
    }
}