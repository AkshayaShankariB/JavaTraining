package Operator;

import java.util.Scanner;

public class Check {

public static String evenodd(int number) {
	if(number%2==0)
		return "Even";
	else {
		String ans=prime(number);
		return ans;
	}
		
}
public static String prime(int num) {
	boolean isPrime=true;
	for(int i=2;i<=num/2;i++) {
		if(num%i==0) {
			isPrime=false;
			break;
		}
	}
	if(isPrime)
		return "Odd-Prime";
	else
		return "Odd-Not prime";
}
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number:");
	int a=sc.nextInt();
	String res=evenodd(a);
	System.out.println(res);
	sc.close();		
}
	}

