
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        String line = br.readLine();
        while (line != null && line.trim().isEmpty()) {
            line = br.readLine();
        }
        if (line == null) return;

        st = new StringTokenizer(line);
        int t = Integer.parseInt(st.nextToken());

        StringBuilder out = new StringBuilder();
        int casesRead = 0;

        while (casesRead < t) {
            if (st == null || !st.hasMoreTokens()) {
                line = br.readLine();
                if (line == null) break;
                st = new StringTokenizer(line);
                continue;
            }

            long n = Long.parseLong(st.nextToken());
            casesRead++;

            long a = -1, b = -1;

            for (long i = 2; i * i <= n; i++) {
                if (n % i == 0) {
                    a = i;
                    n /= i;
                    break;
                }
            }

            if (a != -1) {
                for (long i = a + 1; i * i <= n; i++) {
                    if (n % i == 0 && i != a) {
                        b = i;
                        n /= i;
                        break;
                    }
                }
            }

            long c = n;
            if (a != -1 && b != -1 && c >= 2 && c != a && c != b) {
                out.append("YES\n");
                out.append(a).append(' ').append(b).append(' ').append(c).append('\n');
            } else {
                out.append("NO\n");
            }
        }

        System.out.print(out.toString());
    }
}