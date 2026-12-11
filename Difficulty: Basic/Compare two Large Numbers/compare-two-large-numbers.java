class Solution {
    int check(String a, String b) {
        String x = a.replaceFirst("^0+(?!$)", "");
        String y = b.replaceFirst("^0+(?!$)", "");

        if(x.length()<y.length()) return 1;
        else if(x.length()>y.length()) return 2;
        else if(x.compareTo(y)<0) return 1;
        else if(x.compareTo(y)>0) return 2;

        return 3;
    }
}