class Solution {
    ArrayList<Integer> wordLengths(String s) {
        // code here
         ArrayList<Integer> al = new ArrayList<>();
        String[] arr = s.split(" ");
        for(int i=0;i<arr.length;i++){
            al.add(arr[i].length());
        }
        return al;
    }
}