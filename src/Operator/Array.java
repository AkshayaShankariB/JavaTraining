package Operator;

public class Array {
public int printarray(int a[],int length) {
	int sum=0;
	for(int i=0;i<length;i++) {
    sum+=a[i];
	}
	return sum;
}
public static Array objref() {
	return new Array();
}
	public static void main(String[] args) {
int arr[]= {10,20,30,40,50};
int sum=objref().printarray(arr,arr.length);
System.out.println("Sum:"+sum);
	}

}
