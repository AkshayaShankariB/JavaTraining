package Operator;

import java.util.Scanner;

public class Prime {

	public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.println("Enter a number:");
int n=sc.nextInt();
System.out.println("Enter another number:");
int m=sc.nextInt();
int min=(n>m)?m:n;
int max=(n>m)?n:m;
System.out.println("Prime numbers are:");
for(int i=min;i<=max;i++) {
	boolean isPrime=true;
	for(int j=2;j<=i/2;j++) {
		if(i%j==0) {
			isPrime=false;
			break;
		}}
		if(isPrime) {
			System.out.println(i);
	}
}
sc.close();

	}

}
