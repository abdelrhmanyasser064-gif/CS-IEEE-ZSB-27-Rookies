

import java.util.Scanner;

public class Main {
    public static void s(int a, int b) {
        if (a >= b) {
            for (int i = 0; i < a; i++) {
                System.out.print(b);
            }
        } else {
            for (int j = 0; j < b; j++) {
                System.out.print(a);
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        s(a, b);
        sc.close();
    }
}