class Solution {
    public int findMissing(int[] arr1,int[] arr2) {
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        int i=0;
        int j=0;
        while(i<arr1.length && j<arr2.length){
            if(arr1[i]!=arr2[j])return arr1[i];
            i++;
            j++;
        }
        return arr1[arr1.length-1];
    }
}