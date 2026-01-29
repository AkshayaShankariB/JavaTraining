package Operator;

public class Book {
String name;
int id;
String author;
int price;
String publisher;
String genre;

	public static void main(String[] args) {
   Book book1=new Book();
   book1.name="ABC";
   book1.id=100;
   book1.author= "DEF";
   book1.price=250;
   book1.publisher="GHI";
   book1.genre="Fictional";
   System.out.println("Book-1");
   System.out.println("Book Name:"+book1.name);
   System.out.println("Book ID:"+book1.id);
   System.out.println("Author Name:"+book1.author);
   System.out.println("Price:"+book1.price);
   System.out.println("Publisher:"+book1.publisher);
   System.out.println("Genre:"+book1.genre);
   System.out.println("-----------------");
   Book book2=new Book();
   book2.name="JKL";
   book2.id=101;
   book2.author= "MNO";
   book2.price=350;
   book2.publisher="PQR";
   book2.genre="Comic";
   System.out.println("Book-2");
   System.out.println("Book Name:"+book2.name);
   System.out.println("Book ID:"+book2.id);
   System.out.println("Author Name:"+book2.author);
   System.out.println("Price:"+book2.price);
   System.out.println("Publisher:"+book2.publisher);
   System.out.println("Genre:"+book2.genre);
   System.out.println("-----------------");
   Book book3=new Book();
   book3.name="STU";
   book3.id=102;
   book3.author= "VWX";
   book3.price=150;
   book3.publisher="YZ";
   book3.genre="Thriller";
   System.out.println("Book-3");
   System.out.println("Book Name:"+book3.name);
   System.out.println("Book ID:"+book3.id);
   System.out.println("Author Name:"+book3.author);
   System.out.println("Price:"+book3.price);
   System.out.println("Publisher:"+book3.publisher);
   System.out.println("Genre:"+book3.genre);
   
	}

}
