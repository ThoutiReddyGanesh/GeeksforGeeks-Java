class Solution {

    public long totalFine(int date, int car[], int fine[]) {
        // code here
      int i=0;
      int j=0;
      int sum=0;
      while(i<car.length && j<fine.length){
          if(date%2==0){
            if(car[i]%2!=0) sum+=fine[i];
            }
          else{
              if(car[i]%2==0) sum+=fine[i];
            }
            i++;
            j++;
        }
    return sum;
    }
}