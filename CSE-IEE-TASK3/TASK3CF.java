
import java.util.Scanner;

public class Main {
    public static double atmBalance(int x, double y) {
        if (x % 5 == 0 && x + 0.50 <= y) {
            return y - x - 0.50;
        }
        return y;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        double y = sc.nextDouble();

        double result = atmBalance(x, y);
        System.out.printf("%.2f%n", result);

        }
}