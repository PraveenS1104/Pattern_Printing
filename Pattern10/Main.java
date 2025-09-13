import java.util.*;
public class Main
{
	public static void main(String[] args) {
		  Scanner scan = new Scanner(System.in);
            int n = scan.nextInt();
            
            for(int i=1;i<=2*n-1;i++){
                int star = i;
                if(i>n){
                    star  = (n*2)-i;
                }
                for(int j=0;j<star;j++){
                    System.out.print("*");
                }
                System.out.println();
            }
          
           
	}
}
