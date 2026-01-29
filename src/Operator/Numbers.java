package Operator;

public class Numbers {
    static void even(int a,int b) {
    	boolean first=true;
    	for(int i=a;i<=b;i++) {
    		if(i%2==0) {
    			if(!first)
    				System.out.print(",");
    			System.out.print(i);
    			first=false;
    		}
    	}
    	System.out.print(".");
    }
	public static void main(String[] args) {
    even(1,5);
	}

}
