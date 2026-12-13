class Solution {
    public String countryAtWar(int[] arr1, int[] arr2) {
        // code here
        int i=0;
        int j=0;
        int a=0;
        int b=0;
        while(i<arr1.length && j<arr2.length){
            if(arr1[i]>arr2[j]) a++;
            else if(arr1[i]<arr2[j]) b++;
     
            i++;
            j++;
        }
        if(a>b) return "A";
        else if(a<b) return "B";
 return "DRAW";
    }
}