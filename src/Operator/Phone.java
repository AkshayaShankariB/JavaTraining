package Operator;

public class Phone {
    String brand;
    int price;
    int ram;
    int storage;
    Phone(String brand1,int price1,int ram1,int storage1){
    	brand=brand1;
    	price=price1;
    	ram=ram1;
    	storage=storage1;
    }
	public static void main(String[] args) {
     Phone phone=new Phone("Samsung",35000,8,256);
     System.out.println("Brand:"+phone.brand);
     System.out.println("Price:"+phone.price+" Rs.");
     System.out.println("RAM:"+phone.ram+" GB");
     System.out.println("Storage capacity:"+phone.storage+" GB");
	}

}
