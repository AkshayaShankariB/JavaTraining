package Operator;

import java.util.Scanner;

public class Armstrong {
public static void check(int num) {
	int sum=0;
	int count=0;
	int ognum=num;
	int number=num;
	while(num>0) {
	    num/=10;
		count++;
	}
	while(ognum>0) {
		int dig=ognum%10;
		sum+=pow(count,dig);
		ognum/=10;
	}
	System.out.println(sum==number ? "Armstrong number" : "Not an Armstrong number");
}

public static int pow(int count,int dig) {
	int res=1;
	for(int i=1;i<=count;i++)
		res=res*dig;
	return res;
}

	public static void main(String[] args) {
 Scanner sc=new Scanner(System.in);
 System.out.println("Enter a number");
 int input=sc.nextInt();
 check(input);
 sc.close();
	}

}
