package Operator;

public class Doublearray {
    public int[] demo(int a[]) {
    	for(int i=0;i<a.length;i++) {
    		a[i]=a[i]*2;
    	}
    	return a;
    }
    public static Doublearray ref() {
    	return new Doublearray();
    }
	public static void main(String[] args) {
    int ar[]= {1,2,3,4,5};
    int arr[]=ref().demo(ar);
    for(int i:arr)
    	System.out.println(i);
	}

}
