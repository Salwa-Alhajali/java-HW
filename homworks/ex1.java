package homewor;
import java.util.*;
public class ex1 {

	public static void main(String[] args) {
		
	
	Scanner input=new Scanner(System.in);
	System.out.println("enter a numper to find the sum of it");
    long num =input.nextLong();
    System.out.println(sumDigits(num));
	
	}
	
	public static int sumDigits(long n) {
			int sum=0;
			while(n!=0) {
				sum+=(n%10);
				n/=10;
			
			}
			return sum;
		}
}
