package Operator;

import java.util.Scanner;

public class Prime2 {

    public static void printprime(int a, int b) {

        for (int i = a; i <= b; i++) {

            if (i <= 1) continue;   // skip 0 and 1

            int count = 0;

            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    count++;
                    break;        // no need to continue checking
                }
            }

            if (count == 0) {
                System.out.println(i);
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int start = sc.nextInt();
        int end = sc.nextInt();

        printprime(start, end);

        sc.close();
    }
}
