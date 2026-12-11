class Solution {
    public String timeToWords(int h, int m) {
        String[] arr= {"",
            "one", "two", "three", "four", "five", 
            "six", "seven", "eight", "nine", "ten", 
            "eleven", "twelve", "thirteen", "fourteen", "fifteen", 
            "sixteen", "seventeen", "eighteen", "nineteen", "twenty", 
            "twenty one", "twenty two", "twenty three", "twenty four", "twenty five", 
            "twenty six", "twenty seven", "twenty eight", "twenty nine"
        };

        String ans="";
        if(m==0) ans=arr[h]+" o' clock";
        else if(m==15) ans="quarter past "+arr[h];
        else if(m==30) ans="half past "+arr[h];
        else if(m==45) ans="quarter to "+arr[h+1];
        else if(m<30) ans=arr[m]+" minutes past "+arr[h];
        else if(m>30) ans=arr[(60-m)]+" minutes to "+arr[h+1];
        return ans;
    }
}