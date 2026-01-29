package Operator;

import java.util.Scanner;

public class Userphone {
    String brand;
    int price;
    int ram;
    int storage;
    Userphone(String brand1,int price1,int ram1,int storage1){
    	brand=brand1;
    	price=price1;
    	ram=ram1;
    	storage=storage1;
    }
	public static void main(String[] args) {
		String b;
		int p;
		int r;
		int s;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the brand:");
		b=sc.next();
		System.out.println("Enter the price:");
		p=sc.nextInt();
		System.out.println("Enter the Ram:");
		r=sc.nextInt();
		System.out.println("Enter the Storage:");
		s=sc.nextInt();
		
     Userphone phone=new Userphone(b,p,r,s);
     System.out.println("Brand:"+phone.brand);
     System.out.println("Price:"+phone.price+" Rs.");
     System.out.println("RAM:"+phone.ram+" GB");
     System.out.println("Storage capacity:"+phone.storage+" GB");
     sc.close();
	}

}
