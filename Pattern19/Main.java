import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int star1 = 0;
        for (int i = 1; i <= n; i++) {
            for(int j=1;j<=n-i+1;j++){
                System.out.print("*");
            }
            for(int k=1;k<=star1;k++){
                System.out.print(" ");
            }
            for(int l=1;l<=n-i+1;l++){
                System.out.print("*");
            }
            star1+=2;
            System.out.println();
        }
        int star2=(2*n)-2;
        for (int i = 1; i <= n; i++) {
            
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int k=0;k<star2;k++){
                System.out.print(" ");
            }
            
            for(int l=1;l<=i;l++){
                System.out.print("*");
            }
            star2-=2;
            System.out.println();
        }
        
        
    }
}
