
import java.util.Scanner;

public class Main {
    public static int serval(int H, int A) {
        int h = H;
        int a = A;
        int count = 0;

        while (h > 0) {
            count++;
            h = h - a;
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int H = sc.nextInt();
        int A = sc.nextInt();

        System.out.println(serval(H, A));
        sc.close();
    }
}