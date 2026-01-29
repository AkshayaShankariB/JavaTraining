package Operator;

public class Evenarray {

    public int[] demo(int a[]) {
    	int count=0;
    	for(int i=0;i<a.length;i++) {
    		if(a[i]%2==0) {
             count++;
    		}
    		}
     int b[]=new int[count];
     int j=0;
     for(int i=0;i<a.length;i++) {
 		if(a[i]%2==0) {
 			b[j++]=a[i];
 		}
 			}
 		return b;

    }
    public static Evenarray ref() {
    	return new Evenarray();
    }
	public static void main(String[] args) {
    int ar[]= {10,20,30,40,50};
    int arr[]=ref().demo(ar);
    for(int i:arr)
    	System.out.println(i);
	}


}
