package homewor;
import java.util.*;
public class ex4 {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		// TODO Auto-generated method stub
		System.out.println("enter the number of sides:");
		int sids=input.nextInt();
		System.out.println("enter the  sides:");
		double tall=input.nextDouble();
		System.out.println("the area is: "+Area(sids,tall));
		
	}
	public static double Area(int n,double s){
		double area=(n*Math.pow(s,2))/(4*Math.tan(Math.PI/n));
		return area;
	}

}
