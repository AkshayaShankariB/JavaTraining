package Operator;

public class College {
   int sid;
   String sname;
   String saddress;
   String sdept;
   
   int pid;
   String pname;
   int psalary;
   String pdept;
   
   public College(int sid,String sname,String saddress,String sdept) {
	   this.sid=sid;
	   this.sname=sname;
	   this.saddress=saddress;
	   this.sdept=sdept;
   }
   
   public College(int pid,String pname,int psalary,String pdept) {
	   this.pid=pid;
	   this.pname=pname;
	   this.psalary=psalary;
	   this.pdept=pdept;
   }
   
   void printStudentData() {
	   System.out.println("Student data");
	   System.out.println("Id:"+sid);
	   System.out.println("Name:"+sname);
	   System.out.println("Address:"+saddress);
	   System.out.println("Department:"+sdept);
   }
   
   void printProfData() {
	   System.out.println("Professor data");
	   System.out.println("Id:"+pid);
	   System.out.println("Name:"+pname);
	   System.out.println("Salary:"+psalary);
	   System.out.println("Department:"+pdept);
   }
	public static void main(String[] args) {
		College Akshaya=new College(100,"Akshaya","XYZ","AI");
		College Sharanya=new College(101,"Sharanya","ABC","AI");
		Akshaya.printStudentData();
		System.out.println("---------------");
		Sharanya.printStudentData();
		System.out.println("---------------");
		College Dhanya=new College(01,"Dhanya",50000,"ML");
		College Srijanya=new College(02,"Srijanya",25000,"ML");
		Dhanya.printProfData();
		System.out.println("---------------");
		Srijanya.printProfData();

	}

}
