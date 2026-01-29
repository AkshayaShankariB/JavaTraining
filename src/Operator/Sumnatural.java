package Operator;

import java.util.Scanner;

public class Sumnatural {
	 public static int sumnat(int num) {
	     int sum=0;
	     for(int i=0;i<=num;i++) {
	    	 sum+=i;
	     }
	     return sum;
	    }
	    
		public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		 System.out.println("enter a number");
		    int num=sc.nextInt();
		    int res=sumnat(num);
		    System.out.println("Sum of digits:"+res);
		    sc.close();
		}
}
