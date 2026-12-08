
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        final int MAX_X = 1_000_000;
        int[] divisors = new int[MAX_X + 1];

        for (int i = 1; i <= MAX_X; i++) {
            for (int j = i; j <= MAX_X; j += i) {
                divisors[j]++;
            }
        }

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        String line = br.readLine();
        while (line != null && line.trim().isEmpty()) {
            line = br.readLine();
        }
        if (line == null) return;

        st = new StringTokenizer(line);
        int n = Integer.parseInt(st.nextToken());

        StringBuilder out = new StringBuilder();
        int readCount = 0;

        while (readCount < n) {
            if (st == null || !st.hasMoreTokens()) {
                line = br.readLine();
                if (line == null) break;
                st = new StringTokenizer(line);
                continue;
            }
            int x = Integer.parseInt(st.nextToken());
            out.append(divisors[x]).append('\n');
            readCount++;
        }

        System.out.print(out.toString());
    }
}