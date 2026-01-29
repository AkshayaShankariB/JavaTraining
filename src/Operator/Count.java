package Operator;

import java.util.Scanner;

public class Count {
	public static int countdigits(int num) {
		int count=0;
		while(num>0) {
			num=num/10;
			count++;
		}
		return count;
		
	}

	public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("enter a number");
    int num=sc.nextInt();
    int res=countdigits(num);
    System.out.println("number of digits:"+res);
    sc.close();
	}



}
