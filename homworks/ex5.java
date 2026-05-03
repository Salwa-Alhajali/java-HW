package homewor;
import java.util.*;
public class ex5 {
	public static void main(String[] args) {
		System.out.println("the pinery code");
		binary(8);
	}
public static void binary(int num) {
	String pinary="";
	while (num!=0) {
		pinary+=(num%2==1?"1":"0");
		num/=2;
	}
	String s="";
	for(int i=pinary.length()-1;i>=0;i--) {
		
		s+=pinary.charAt(i);
	}
	pinary=s;
	System.out.println(pinary);
}
}
