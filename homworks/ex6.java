package homewor;
import java.util.Scanner;
public class ex6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input=new Scanner(System.in);
		System.out.println("enter the numper");
	    int num=input.nextInt();
	    System.out.println(factoreal1(num));
	}
	public static int  factoreal1(int n) {
		if( n==0 ) {
			return 1;
		}
		else {
		     return(n*factoreal1(n-1));
		}
	}

}
