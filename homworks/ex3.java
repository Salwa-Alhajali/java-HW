package homewor;

public class ex3 {
	public static void main(String[] args) {

System.out.println("the sum of brims");
		int sum=0;
	for (int i=2;i<=10000;i++) {
		if(isPrime(i))System.out.println(i+"is brem");
		sum+=(isPrime(i)? 1:0);
		
	}System.out.println(sum)	;
	}
	public static boolean isPrime(int number) {
			if(number<=1) {
				return false;
			}
		for(int i=2;i<number/2+1;i++) {
				if(number%i ==0) {
					return false;
				}
			
		}
		return true;
	}
}
