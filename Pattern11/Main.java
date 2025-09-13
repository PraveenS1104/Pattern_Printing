import java.util.*;

public class Main{
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        int n=scan.nextInt();
         int start  = 0;
        for(int i=1;i<=n;i++){
           if(i%2==0){
               start=0;
           }
           else{
               start=1;
           }
            for(int j=1;j<=i;j++){
                System.out.print(start);
                start = 1-start;
            }
            System.out.println();
        }
        
    }
    
}