class Solution {
    static String findDay(int day, int month, int year) {
        // Code Here
        Calendar c=Calendar.getInstance();
        c.set(year,month-1,day);

        String s[]={"SUNDAY","MONDAY","TUESDAY","WEDNESDAY","THURSDAY","FRIDAY","SATURDAY"};

        return s[c.get(Calendar.DAY_OF_WEEK)-1];
    }
}