package Operator;

import java.util.Scanner;

public class Vowscons {
	public static String check(char ch)  {
		if(ch=='a'|| ch=='e'|| ch=='i'|| ch=='o'|| ch=='u'|| ch=='A'|| ch=='E'||ch=='I'|| ch=='O'||ch=='U') {
			return "vowel";
		}
		else {
			return "consonant";
		}
	}

		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			 System.out.println("enter a character");
			    char ch=sc.next().charAt(0);
			    String res=check(ch);
			    System.out.println("Sum of digits:"+res);
			    sc.close();
		}
}
