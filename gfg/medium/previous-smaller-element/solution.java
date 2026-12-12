class Solution {
    public static ArrayList<Integer> prevSmaller(int[] arr) {
        // code here
        ArrayList<Integer> al=new ArrayList<>();
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<arr.length;i++){
            while(!st.isEmpty() && arr[i]<=st.peek())
                st.pop();
                if(st.isEmpty()) al.add(-1);
                else al.add(st.peek());
            st.push(arr[i]);
            
        }
        return al;
    }
}