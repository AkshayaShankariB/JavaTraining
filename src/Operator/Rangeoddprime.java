package Operator;

import java.util.Scanner;

public class Rangeoddprime {
	public void printprime(int start,int end) {
		for(int i=start;i<=end;i++) {
			boolean isPrime=true;
			for(int j=2;j<i;j++)
				{
				if(i%j==0)
				{
				isPrime=false;
				break;
				}	}
			
		    if(isPrime && i %2!=0)
		    	System.out.print(i+" ");
		}
	}

	
public static Rangeoddprime ref() {
	return new Rangeoddprime();
}
	public static void main(String[] args) {
   Scanner sc=new Scanner(System.in);
   int start,end;
   System.out.println("Enter the start:");
   start=sc.nextInt();
   System.out.println("Enter the end:");
   end=sc.nextInt();
   ref().printprime(start,end);
   sc.close();
	}

}
