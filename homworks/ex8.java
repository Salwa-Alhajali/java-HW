package homewor;

public class ex7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		reverseDisplay(1234);
	}
	
	public static void reverseDisplay(int value) {
		int sum=0;
		while (value!=0) {
			sum+=value%10;
			value/=10;
			sum*=(value%10 == 0?1:10);
			
			
		}
		System.out.println(sum);
		
	}
}
