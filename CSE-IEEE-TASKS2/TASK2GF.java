
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int q = scanner.nextInt();

        for (int tc = 0; tc < q; tc++) {
            int n = scanner.nextInt();
            String s = scanner.next();
            String t = scanner.next();

            int[] cntS = new int[26];
            int[] cntT = new int[26];

            for (int i = 0; i < s.length(); i++) {
                cntS[s.charAt(i) - 'a']++;
            }

            for (int i = 0; i < t.length(); i++) {
                cntT[t.charAt(i) - 'a']++;
            }

            boolean ok = true;
            for (int i = 0; i < 26; i++) {
                if (cntS[i] != cntT[i]) {
                    ok = false;
                    break;
                }
            }

            System.out.println(ok ? "YES" : "NO");
        }

        scanner.close();
    }
}