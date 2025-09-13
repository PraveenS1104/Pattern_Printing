import java.util.*;

public class Main{
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        int n=scan.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=0;j<i;j++){
                int a = j+65;
                char res = (char)a; 
                System.out.print(res+" ");
            }
            System.out.println();
        }

    }
    
}