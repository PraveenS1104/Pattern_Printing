import java.util.*;
public class Main
{
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		int n= scan.nextInt();
		
		for(int i=1;i<=n;i++){
		    int num = 0;
		        
		    for(int j=n;j>=i;j--){
		        int ch = num+65;
		        char res = (char)ch;
		        System.out.print(res+" ");
		        num++;
		    }
		    System.out.println();
		}
	}
}
