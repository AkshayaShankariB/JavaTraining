package Operator;

public class Flipkart {
    String name;
    long cno;
    String emailid;
    String address;
    String product;
    
	public static void main(String[] args) {
    Flipkart user1=new Flipkart();
    user1.name="Sharanya";
    user1.cno=1234567890;
    user1.emailid="sharanya@gmail.com";
    user1.address="ABC";
    user1.product="ipad";
    
    Flipkart user2=new Flipkart();
    user2.name="Dhanya";
    user2.cno=234567890;
    user2.emailid="dhanya@gmail.com";
    user2.address="DEF";
    user2.product="Macbook";
    
    Flipkart user3=new Flipkart();
    user3.name="Srijanya";
    user3.cno=345678902;
    user3.emailid="srijanya@gmail.com";
    user3.address="HIJ";
    user3.product="Iphone";
    
    System.out.println(user1.name);
    System.out.println(user1.emailid);
    System.out.println(user1.product);
    System.out.println("------------");
    System.out.println(user2.name);
    System.out.println(user2.emailid);
    System.out.println(user2.product);
    System.out.println("------------");
    System.out.println(user3.name);
    System.out.println(user3.emailid);
    System.out.println(user3.product);
    
    
	}

}
