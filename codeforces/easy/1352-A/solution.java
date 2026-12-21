import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int ts=sc.nextInt();
        for(int i=0;i<ts;i++){
            int n=sc.nextInt();
            int p=1;
            ArrayList<Integer> al=new ArrayList<>();
            while(n!=0){
                int rem=n%10;
                if(rem!=0){
                    al.add(rem*p);
                }
                p=p*10;
                n=n/10;
            }
            System.out.println(al.size());
            for(int j=0;j<al.size();j++) System.out.print(al.get(j)+" ");
            System.out.println();
            
        }
    }
}