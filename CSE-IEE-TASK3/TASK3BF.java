
import java.util.Scanner;

public class Main {
    public static void restorePicture(int n, int k, int[] r) {
        for (int i = 1; i < 2 * n; i += 2) {
            if (k == 0) {
                break;
            }

            if (r[i] - 1 > r[i - 1] && r[i] - 1 > r[i + 1]) {
                r[i]--;
                k--;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int totalPoints = 2 * n + 1;
        int[] r = new int[totalPoints];
        for (int i = 0; i < totalPoints; i++) {
            r[i] = sc.nextInt();
        }

        restorePicture(n, k, r);

        for (int i = 0; i < totalPoints; i++) {
            System.out.print(r[i]);
            if (i < totalPoints - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();

        sc.close();
    }
}