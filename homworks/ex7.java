package homewor;

public class ex8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("the serees is :"+m(2));
	}
public static double m(int n) {
	if(n==1) {
		return 1.0;
		
	}
	return (1.0/n + m(n-1));
}
}
