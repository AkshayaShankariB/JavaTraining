package Operator;

import java.util.Scanner;

public class Stat {

	public static void main(String[] args) {
   Scanner sc=new Scanner(System.in);
   System.out.println("1.Withdraw");
   System.out.println("2.Deposit");
   System.out.println("3.Check balance");
   System.out.println("4.Exit");
   int choice=sc.nextInt();
   switch(choice) {
   case 1:{
	   System.out.println("withdraw");
	   break;
   }
   case 2:{
	   System.out.println("2.deposit");
	   break;
   }
	case 3:{
		System.out.println("3.Check balance");
		break;
	}
	case 4:{
		System.out.println("Exit");
		break;
	}
	default:System.out.println("wrong choice");

}
   sc.close();
	}
}