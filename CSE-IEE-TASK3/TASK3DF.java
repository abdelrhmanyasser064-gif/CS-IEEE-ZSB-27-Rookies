
import java.util.Scanner;

public class Main {
    public static int countDigits(int N, int K) {
        int digits = 0;
        while (N > 0) {
            digits++;
            N = N / K;
        }
        return digits;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();

        System.out.println(countDigits(N, K));
        sc.close();
    }
}