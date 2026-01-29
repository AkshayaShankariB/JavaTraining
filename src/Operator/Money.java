package Operator;

public class Money {

	public static void main(String[] args) {
    int amount=5023;
    int count2000=0,count500=0,count50=0,count10=0,count1=0;
    while(amount>=2000) {
    	amount-=2000;
    	count2000++;
    }
    while(amount>=500) {
    	amount-=500;
    	count500++;
    }

    while(amount>=50) {
    	amount-=50;
    	count50++;
    }

    while(amount>=10) {
    	amount-=10;
    	count10++;
    }
    while(amount>=1) {
    	amount-=1;
    	count1++;
    }
System.out.println("2000rs:"+count2000);
System.out.println("500rs:"+count500);
System.out.println("50rs:"+count50);
System.out.println("10rs:"+count10);
System.out.println("1rs:"+count1);

	}

}
