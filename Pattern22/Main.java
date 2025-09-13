import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		
		for(int i=1;i<=(2*n-1);i++){
		    
		    for(int j=1;j<=(2*n-1);j++){
		        int top = i-1;
		        int left = j-1;
		        int right = (2*n-1)-j;
		        int bottom = (2*n-1)-i;
		        System.out.print(n-Math.min(Math.min(top,bottom),Math.min(left,right)));
		    }
		    
		    System.out.println();
		}
		
	}
}
