package homewor;

public class ex9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(sumDigits(345));
	}
	public static int sumDigits(long n){
		long sum=0;
		if(n%10==0) {
			return (int) n;
		}
		return (int)((n%10)+ sumDigits(n/10));
		
	}
}
