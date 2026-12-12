class Solution {
    static ArrayList<Integer> nextSmallerEle(int[] arr) {
        // code here
        ArrayList<Integer> al=new ArrayList<>();
        Stack<Integer> st=new Stack<>();

        for(int i=arr.length-1;i>=0;i--){
            while(!st.isEmpty()&&arr[i]<=st.peek())
                st.pop();

            if(st.isEmpty())
                al.add(0,-1);
            else
                al.add(0,st.peek());
            st.push(arr[i]);
        }

        return al;
    
    }
}