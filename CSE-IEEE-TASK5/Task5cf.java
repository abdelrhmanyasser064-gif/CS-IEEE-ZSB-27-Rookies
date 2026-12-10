
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine().trim());
        StringTokenizer st = new StringTokenizer(br.readLine());

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

       
        Random rand = new Random();
        for (int i = 0; i < n; i++) {
            int r = rand.nextInt(n);
            int temp = arr[i];
            arr[i] = arr[r];
            arr[r] = temp;
        }

        Arrays.sort(arr);

        int distinctCount = 1;
        for (int i = 1; i < n; i++) {
            if (arr[i] != arr[i - 1]) {
                distinctCount++;
            }
        }

        System.out.println(distinctCount);
    }
}