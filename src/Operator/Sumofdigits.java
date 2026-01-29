package Operator;

import java.util.Scanner;

public class Sumofdigits {
	 public static int sumdig(int num) {
     	int sum=0;
     	while(num>0) {
     		
     		int digit=num%10;
     		sum=sum+digit;
     		num/=10;	
     	}
     	return sum;
     	
     }
	public static void main(String[] args) {
 Scanner sc=new Scanner(System.in);
 System.out.println("enter a number");
 int num=sc.nextInt();
 int res=sumdig(num);
 System.out.println("Sum of digits:"+res);
 sc.close();

	}
}
