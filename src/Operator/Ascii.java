package Operator;

public class Ascii {
public void printascii() {
	for(int i=48;i<=122;i++)
	{
		System.out.println((char)i+"->"+i);
	}
}
	public static void main(String[] args) {
  Ascii a=new Ascii();
  a.printascii();
	}

}
