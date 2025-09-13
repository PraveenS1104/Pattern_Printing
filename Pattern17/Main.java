import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		for(int i=1;i<=n;i++){
		    for(int j=1;j<=n-i;j++){
		        System.out.print(" ");
		    }
		    char ch= 'A';
		    int midpoint = ((2*i-1)/2)+1;
		    for(int k=1;k<=(2*i)-1;k++){
		        System.out.print(ch);
		        if(k<midpoint){
		            ch++;
		        }        
		        else{
		            ch--;
		        }
		    }
		    
		    for(int l=1;l<=n-i;l++){
		        System.out.print(" ");
		    }
		    System.out.println();
		}
	}
}
