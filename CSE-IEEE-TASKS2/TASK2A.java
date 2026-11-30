import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        
        int t = s.nextInt();

        for (int i = 0; i < t; i++) {
            int n = s.nextInt();
            String str = s.next();

            boolean[] seen = new boolean[26];
            int count = 0;

            for (int j = 0; j < n; j++) {
                int idx = str.charAt(j) - 'A';

                if (!seen[idx]) {
                    count += 2;
                    seen[idx] = true;
                } else {
                    count++;
                }
            }

            System.out.println(count);
        }

        s.close();
    }
}