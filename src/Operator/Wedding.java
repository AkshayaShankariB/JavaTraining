package Operator;

import java.util.Scanner;

public class Wedding {
    public static String wed(String name) {
    	return "I will marry "+name;
    }
	public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter name:");
    String name=sc.next();
    String res=wed(name);
    System.out.println(res);
    sc.close();   
	}
}