
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.Arrays;
import java.util.Comparator;

public class Main {
    static class Element {
        int val;
        int idx;

        Element(int val, int idx) {
            this.val = val;
            this.idx = idx;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        long x = Long.parseLong(st.nextToken());

        Element[] arr = new Element[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            int val = Integer.parseInt(st.nextToken());
            arr[i] = new Element(val, i + 1); 
        }

      
        Arrays.sort(arr, Comparator.comparingInt(a -> a.val));

        int left = 0;
        int right = n - 1;

        while (left < right) {
            long sum = (long) arr[left].val + arr[right].val;

            if (sum == x) {
                System.out.println(arr[left].idx + " " + arr[right].idx);
                return;
            } else if (sum < x) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println("IMPOSSIBLE");
    }
}