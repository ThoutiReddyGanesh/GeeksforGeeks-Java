class Solution {
    public String[] splitString(String s) {
        // code here
        ArrayList<String> ans=new ArrayList<>();
        String a=s.replaceAll("[^a-zA-Z]","");
        String b=s.replaceAll("[^0-9]","");
        String c=s.replaceAll("[a-zA-Z0-9]","");
        if(a.equals("")) a="-1";
        if(b.equals("")) b="-1";
        if(c.equals("")) c="-1";
        ans.add(a);
        ans.add(b);
        ans.add(c);
           return ans.toArray(new String[0]);
    }
}
