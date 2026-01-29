package Operator;

public class Checkcube {
 public static void cube(int num) {
	 boolean flag=false;
	 for(int i=1;i<=num/3;i++) {
		 if(i*i*i==num) {
			 flag=true;
			 break;
		 }
	 }
	 if(flag)
		 System.out.println("Perfect cube");
	 else
		 System.out.println("Not a perfect cube");
 }
	public static void main(String[] args) {
		int number=1000;
		cube(number);

	}

}
