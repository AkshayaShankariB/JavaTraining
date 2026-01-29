package Operator;

public class Flipkart2 {
   int sid;
   String sname;
   String slocation;
   int srating;
   String scategory;
   String semail;
   Long sphone;
   
   int cid;
   String cname;
   String cemail;
   long cphone;
   String caddress;
   String cpaymentmethod;
   String product;
   
   public Flipkart2(int sid,String sname,String slocation,int srating,String scategory,String semail,long sphone) {
	   this.sid=sid;
	   this.sname=sname;
	   this.slocation=slocation;
	   this.srating=srating;
	   this.scategory=scategory;
	   this.semail=semail;
	   this.sphone=sphone;
   }
   
   public Flipkart2(int cid,String cname,String cemail,long cphone,String caddress,String cpaymentmethod,String product){
	   this.cid=cid;
	   this.cname=cname;
	   this.cemail=cemail;
	   this.cphone=cphone;
	   this.caddress=caddress;
	   this.cpaymentmethod=cpaymentmethod;
	   this.product=product;
   }
   
   void printSeller() {
	   System.out.println("Seller data");
	   System.out.println("ID:"+sid);
	   System.out.println("Name:"+sname);
	   System.out.println("Location:"+slocation);
	   System.out.println("Ratings:"+srating);
	   System.out.println("Product Category:"+scategory);
	   System.out.println("Email:"+semail);
	   System.out.println("Contact No.:"+sphone);
   }
   
   void printCustomer() {
	   System.out.println("Customer data");
	   System.out.println("ID:"+cid);
	   System.out.println("Name:"+cname);
	   System.out.println("Email:"+cemail);
	   System.out.println("Phone No.:"+cphone);
	   System.out.println("Address:"+caddress);
	   System.out.println("Payment Method:"+cpaymentmethod);
	   System.out.println("Product:"+product);
   }
	public static void main(String[] args) {
		Flipkart2 Akshaya=new Flipkart2(001,"Akshaya","XYZ",5,"Cosmetics","akshaya@gmail.com",123456789);
		Flipkart2 Sharanya=new Flipkart2(002,"Sharanya","ABC",10,"Electronics","sharanya@gmail.com",23456789);
		Akshaya.printSeller();
		System.out.println("---------------");
		Sharanya.printSeller();
		System.out.println("---------------");
		Flipkart2 Dhanya=new Flipkart2(101,"Dhanya","dhanya@gmail.com",456789000,"PQR","UPI","Sandles");
		Flipkart2 Srijanya=new Flipkart2(02,"Srijanya","srijanya@gmail.com",250000000,"STU","COD","Phone");
		Dhanya.printCustomer();
		System.out.println("---------------");
		Srijanya.printCustomer();
	}

}
