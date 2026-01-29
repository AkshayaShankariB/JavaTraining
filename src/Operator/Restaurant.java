package Operator;

import java.util.Scanner;

public class Restaurant {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
    System.out.println("Welcome to the Restaurant");
    System.out.println("Select you option");
    System.out.println("1.Veg");
    System.out.println("2.Non-veg");
    int ch=sc.nextInt();
    switch(ch) {
    case 1:{
    	System.out.println("Which one would you prefer...");
    	System.out.println("1.North Indian");
    	System.out.println("2.South Indian");
    	System.out.println("3.French food");
    	int choice=sc.nextInt();
    	switch(choice) {
    	case 1:{
        	System.out.println("In North Indian we have..");
        	System.out.println("1.Paratha - Rs 100");
        	System.out.println("2.Paneer - Rs 200");
        	System.out.println("3.Rice - Rs 70");
        	int food=sc.nextInt();
        	if(food>3) {
        		System.out.println("Invalid choice..");
        	}
        	else
        	System.out.println("Your order is placed..Thank you");
        	break;
}
    	case 2:{
    		System.out.println("In South Indian we have..");
        	System.out.println("1.Dosa – Rs 80");
        	System.out.println("2.Idli – Rs 50");
        	System.out.println("3.Sambar – Rs 60");
        	int food=sc.nextInt();
        	if(food>3) {
        		System.out.println("Invalid choice..");
        	}
        	else
        	System.out.println("Your order is placed..Thank you");
        	break;
    	}
    	case 3:{
    		System.out.println("In French food we have..");
        	System.out.println("1.Ratatouille – Rs 450");
        	System.out.println("2.French Onion Soup – Rs 380");
        	System.out.println("3.Vegetable Quiche – Rs 420");
        	int food=sc.nextInt();
        	if(food>3) {
        		System.out.println("Invalid choice..");
        	}
        	else
        	System.out.println("Your order is placed..Thank you");
        	break;
    	}
    	default:System.out.println("Invalid choice..");

    	}
    	break;

    }
    case 2: {
    	System.out.println("Which one would you prefer...");
    	System.out.println("1.North Indian");
    	System.out.println("2.South Indian");
    	System.out.println("3.French food");
    	System.out.println("4.Japanese food");
    	int choice=sc.nextInt();
    	switch(choice) {
    	case 1:{
        	System.out.println("In North Indian we have..");
        	System.out.println("1.Butter Chicken – Rs 320");
        	System.out.println("2.Chicken Tikka – Rs 280");
        	System.out.println("3.Rogan Josh – Rs 360");
        	int food=sc.nextInt();
        	if(food>3) {
        		System.out.println("Invalid choice..");
        	}
        	else
        	System.out.println("Your order is placed..Thank you");
        	break;
}
    	case 2:{
    		System.out.println("In South Indian we have..");
        	System.out.println("1.Chicken Chettinad – Rs 300");
        	System.out.println("2.Kerala Fish Curry – Rs 280");
        	System.out.println("3.Mutton Sukka – Rs 380");
        	int food=sc.nextInt();
        	if(food>3) {
        		System.out.println("Invalid choice..");
        	}
        	else
        	System.out.println("Your order is placed..Thank you");
        	break;
    	}
    	case 3:{
    		System.out.println("In French food we have..");
        	System.out.println("1.Coq au Vin (Chicken) – Rs 650");
        	System.out.println("2.Duck Confit – Rs 800");
        	System.out.println("3.Herb-Roasted Chicken – Rs 600");
        	int food=sc.nextInt();
        	System.out.println("Your order is placed..Thank you");
        	break;
    	}
    	case 4:{
    		System.out.println("In Japanese food we have..");
        	System.out.println("1.Sushi – Rs 700");
        	System.out.println("2.Ramen – Rs 550");
        	System.out.println("3.Teriyaki Chicken – Rs 600");
        	int food=sc.nextInt();
        	if(food>3) {
        		System.out.println("Invalid choice..");
        	}
        	else
        	System.out.println("Your order is placed..Thank you");
        	break;
        	
    	}
    	default:System.out.println("Invalid choice..");

    	}
    	break;
    }
	default:System.out.println("Invalid choice..");

    }
    sc.close();
	}

}
