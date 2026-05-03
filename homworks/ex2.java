package homewor;
import java.util.Scanner;
public class ex2 {

	public static void main(String[] args) {
		Scanner input =new Scanner(System.in);
		System.out.println("enter the number");
		 int num =input.nextInt();
		 reverse(num);
			

	}
	public static void reverse(int number) {
		String num= number+"",rev="";
		for(int i=num.length()-1;i>=0;i--) {
			rev+=num.charAt(i);
			
		}
		number = Integer.parseInt(rev);
	    System.out.println(number);
		
	}

}
