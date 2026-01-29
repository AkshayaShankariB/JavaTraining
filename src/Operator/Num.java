 package Operator;

public class Num {
    public int printnum(int a,int b) {
    	int sum=0,product=1,finalsum=0;
    	for(int i=a;i<=b;i++) {
    		if(i%2==0) {
    			sum+=i;
    		}
    		else
    			product*=i;
    	}
    	finalsum=sum+product;
    	return finalsum;
    }
	public static void main(String[] args) {
 int start=1,end=5;
 Num a=new Num();
 int res1=a.printnum(start, end);
 System.out.println(res1);
	}

}
