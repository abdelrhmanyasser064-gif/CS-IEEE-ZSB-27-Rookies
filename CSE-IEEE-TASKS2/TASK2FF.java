import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        int h1 = scanner.nextInt();
        int h2 = scanner.nextInt();
        int h3 = scanner.nextInt();
        int w1 = scanner.nextInt();
        int w2 = scanner.nextInt();
        int w3 = scanner.nextInt();

       
        if (h1 + h2 + h3 != w1 + w2 + w3) {
            System.out.println(0);
            return;
        }

        long ways = 0;


        for (int a11 = 1; a11 <= h1 - 2; a11++) {
            for (int a12 = 1; a12 <= h1 - a11 - 1; a12++) {
                int a13 = h1 - a11 - a12;
                if (a13 < 1) {
                    continue;
                }

  
                for (int a21 = 1; a21 <= h2 - 2; a21++) {
                    for (int a22 = 1; a22 <= h2 - a21 - 1; a22++) {
                        int a23 = h2 - a21 - a22;
                        if (a23 < 1) {
                            continue;
                        }

                     
                        int a31 = w1 - a11 - a21;
                        int a32 = w2 - a12 - a22;
                        int a33 = w3 - a13 - a23;

                        if (a31 >= 1 && a32 >= 1 && a33 >= 1 && (a31 + a32 + a33 == h3)) {
                            ways++;
                        }
                    }
                }
            }
        }

        System.out.println(ways);
        scanner.close();
    }
}