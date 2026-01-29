package Operator;

import java.util.Scanner;

public class Primehw {

    public static void printprime(int a, int b) {
    	int sum=0;
        for (int i = a; i <= b; i++) {
            if (i <= 1) continue;   
            int count = 0;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    count++;
                    break;
                    }
            }
            if (count == 0) {
                System.out.println(i);
                sum+=i;
            }}
            System.out.println("Sum of the above prime numbers:"+sum);
      
        int countsum=0;
        for (int k = 2; k < sum; k++) {
            if (sum % k == 0) {
                countsum++;
                break;
                }}
          System.out.println((countsum==0) ? "Sum is also a prime no.":"Sum is not a prime no.");
        }
 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter start:");
        int start = sc.nextInt();
        System.out.println("Enter end:");
        int end = sc.nextInt();
        printprime(start, end);
        sc.close();
    }
}
