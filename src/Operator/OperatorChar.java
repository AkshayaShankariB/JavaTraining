package Operator;

public class OperatorChar {

	public static void main(String[] args) {
		 int a=5;
		 System.out.println(a+a+'a'+"a"+'a');
		System.out.println("10"+20+"Hi"+"Hi"+10+20);
		a=10;
		String b="20";
		System.out.println(a+b+30);
		System.out.println("1"+2+3+4+5);
		System.out.println(1+2+"3"+(4+5));
		System.out.println("10"+true);
		System.out.println(2+3+"4"+5+6);
		a=5;
		int d=10;
		System.out.println("Result is: "+a+d*2);
		int x=2;
		System.out.println(x+x+"x"+x+x);
		System.out.println("A"+1+2+3+"B"+4+5);
		a=1+2;
		String s="Test"+a+3*2;
		System.out.println(s);
		int n=4;
		System.out.println("Result is:"+n+(n+1)+(n*2));
		System.out.println("Total: "+10+20+"="+(10+20));
		a=1;
		System.out.println("Sum: "+a+ a++ + ++a);
	

	}

}
