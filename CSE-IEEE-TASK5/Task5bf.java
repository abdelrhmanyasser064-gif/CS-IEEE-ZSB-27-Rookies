
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        long n = Long.parseLong(st.nextToken());
        long totalSum = n * (n + 1) / 2;

  
        if (totalSum % 2 != 0) {
            System.out.println("NO");
            return;
        }

        System.out.println("YES");
        ArrayList<Long> set1 = new ArrayList<>();
        ArrayList<Long> set2 = new ArrayList<>();
        long target = totalSum / 2;

    
        for (long i = n; i >= 1; i--) {
            if (i <= target) {
                set1.add(i);
                target -= i;
            } else {
                set2.add(i);
            }
        }

  
        StringBuilder sb = new StringBuilder();

 
        sb.append(set1.size()).append("\n");
        for (int i = 0; i < set1.size(); i++) {
            sb.append(set1.get(i));
            if (i < set1.size() - 1) sb.append(" ");
        }
        sb.append("\n");

        
        sb.append(set2.size()).append("\n");
        for (int i = 0; i < set2.size(); i++) {
            sb.append(set2.get(i));
            if (i < set2.size() - 1) sb.append(" ");
        }
        sb.append("\n");

        System.out.print(sb.toString());
    }
}