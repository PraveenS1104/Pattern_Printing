import java.util.*;

public class Main{
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        int n=scan.nextInt();
       int space = 2*n-2;
        for(int i=1;i<=n;i++){
             
           for(int j=1;j<=i;j++){
               System.out.print(j);
           }
           for(int k=1;k<=space;k++){
              System.out.print(" ");
              
           }
           for(int l=i;l>=1;l--){
               System.out.print(l);
           }
           space-=2;
           System.out.println();
        }
        
    }
    
}