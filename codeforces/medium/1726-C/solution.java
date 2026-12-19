import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int tc=sc.nextInt();
        for(int j=0;j<tc;j++){
            int n=sc.nextInt();
            String s=sc.next();
        int c=0;
        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(i)=='(' && s.charAt(i+1)=='(') c++;
        }
        System.out.println(c+1);
        }
    }
}