package Operator;

import java.util.Scanner;

public class AB {

	public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.println("1.Red Rose 30");
      System.out.println("2.Barbie doll 200");
      System.out.println("3.Silk chocolate 250");
      System.out.println("4.Yellow Rose 50");
      System.out.println("5.ring 100");
      System.out.println("Enter the choice");
      int choice=sc.nextInt();
      switch(choice) {
      case 1:{
    	  System.out.println("Are you her BF?");
    	  System.out.println("1.Yes");
    	  System.out.println("2.No");
    	  int opt=sc.nextInt();
    	  switch(opt) {
    	  case 1:{
    		  System.out.println("Enter the password:");
    		  int pass=sc.nextInt();
    		  if(pass== 143) {
    			  System.out.println("Payment done");
    		  }
    		  else
    			  System.out.println("Wrong password");
    		  break;
    	  }
    	  case 2:{
    	  System.out.println("Red Rose price is 30rs");
    	  System.out.println("Enter the amount");
    	  int amount=sc.nextInt();
    	  if(amount>=30) {
    		  System.out.println("Payment done");
    		  System.out.println("Thank you❤️");
    	  }else
    	  { 
    		  System.out.println("Cannot be possible");
    	  }
    	  break;
      }
    	  }
    	  break;
	}
      case 2:{
    	  System.out.println("Are you her BF?");
    	  System.out.println("1.Yes");
    	  System.out.println("2.No");
    	  int opt=sc.nextInt();
    	  switch(opt) {
    	  case 1:{
    		  System.out.println("Enter the password:");
    		  int pass=sc.nextInt();
    		  if(pass== 143) {
    			  System.out.println("Payment done");
    		  }
    		  else
    			  System.out.println("Wrong password");
    		  break;
    	  }
    	  case 2:{
    	  System.out.println("Barbie doll price is 200rs");
    	  System.out.println("Enter the amount");
    	  int amount=sc.nextInt();
    	  if(amount>=200) {
    		  System.out.println("Payment done");
    		  System.out.println("Thank you❤️");
    	  }else
    	  { 
    		  System.out.println("Cannot be possible");
    	  }
    	  break;
      }
    	  }
    	  break;
	}

      case 3:{
    	  System.out.println("Are you her BF?");
    	  System.out.println("1.Yes");
    	  System.out.println("2.No");
    	  int opt=sc.nextInt();
    	  switch(opt) {
    	  case 1:{
    		  System.out.println("Enter the password:");
    		  int pass=sc.nextInt();
    		  if(pass== 143) {
    			  System.out.println("Payment done");
    		  }
    		  else
    			  System.out.println("Wrong password");
    		  break;
    	  }
    	  case 2:{
    	  System.out.println("Silk chocolate price is 250rs");
    	  System.out.println("Enter the amount");
    	  int amount=sc.nextInt();
    	  if(amount>=250) {
    		  System.out.println("Payment done");
    		  System.out.println("Thank you❤️");
    	  }else
    	  { 
    		  System.out.println("Cannot be possible");
    	  }
    	  break;
      }
    	  }
    	  break;
	}

      case 4:{
    	  System.out.println("Are you her BF?");
    	  System.out.println("1.Yes");
    	  System.out.println("2.No");
    	  int opt=sc.nextInt();
    	  switch(opt) {
    	  case 1:{
    		  System.out.println("Enter the password:");
    		  int pass=sc.nextInt();
    		  if(pass== 143) {
    			  System.out.println("Payment done");
    		  }
    		  else
    			  System.out.println("Wrong password");
    		  break;
    	  }
    	  case 2:{
    	  System.out.println("Yellow rose price is 50rs");
    	  System.out.println("Enter the amount");
    	  int amount=sc.nextInt();
    	  if(amount>=50) {
    		  System.out.println("Payment done");
    		  System.out.println("Thank you❤️");
    	  }else
    	  { 
    		  System.out.println("Cannot be possible");
    	  }
    	  break;
      }
    	  }
    	  break;
	}

      case 5:{
    	  System.out.println("Are you her BF?");
    	  System.out.println("1.Yes");
    	  System.out.println("2.No");
    	  int opt=sc.nextInt();
    	  switch(opt) {
    	  case 1:{
    		  System.out.println("Enter the password:");
    		  int pass=sc.nextInt();
    		  if(pass== 143) {
    			  System.out.println("Payment done");
    		  }
    		  else
    			  System.out.println("Wrong password");
    		  break;
    	  }
    	  case 2:{
    	  System.out.println("Ring price is 100rs");
    	  System.out.println("Enter the amount");
    	  int amount=sc.nextInt();
    	  if(amount>=100) {
    		  System.out.println("Payment done");
    		  System.out.println("Thank you❤️");
    	  }else
    	  { 
    		  System.out.println("Cannot be possible");
    	  }
    	  break;
      }
    	  }
    	  break;
	}

    default:System.out.println("Wrong choice");  

}
      sc.close();
	}
	
}
