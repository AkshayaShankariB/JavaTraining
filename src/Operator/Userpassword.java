package Operator;

import java.util.Scanner;

public class Userpassword {
	public int total(int start,int end) {
		int sum=0;
		for(int i=start;i<=end;i++) {
			if(i%2==0) {
				int digit=i%10;
				sum+=digit;
			}
		}
		return sum;
	}

	public static Userpassword ref() {
		return new Userpassword();
	}
	public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  int username,password;
  System.out.println("Enter the username:");
  username=sc.nextInt();
  System.out.println("Enter the password:");
  password=sc.nextInt();
  if(username==123 && password==456) {
	  System.out.println("Enter the start:");
	  int start=sc.nextInt();
	  System.out.println("Enter the end:");
	  int end=sc.nextInt();
	  int sum=ref().total(start,end);
	  System.out.println("Sum:"+sum);
  }
  else
	  System.out.println("Cannot access");
  sc.close();
	}

}
