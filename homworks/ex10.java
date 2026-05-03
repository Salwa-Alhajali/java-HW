package homewor;
import java.util.Scanner;

public class ex10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner input = new Scanner(System.in);
		System.out.println("enter num1");
		int num1=input.nextInt();
		System.out.println("enter num2");
		int num2=input.nextInt();
		if(num2>num1) {
					int d=num1;
					while(d !=0) {
						if(num2%d == 0 && num1%d == 0) {
							System.out.print(d+"is the (GCD) ");
							break;
							
						}
						System.out.print(d+"no (GCD) ");
						d-=1;
						
					
						
						
				
			}

		}

	}

}
