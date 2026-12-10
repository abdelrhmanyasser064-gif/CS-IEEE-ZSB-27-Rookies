
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] arr = new int[n]; 
        
        for (int i = 0; i < n; i++) {
            arr[i] = s.nextInt(); 
        }

        for (int j = 0; j < n; j++) {
            if (j == 0) { 
                System.out.print("0 ");
            } else {
                boolean found = false;
                for (int x = j - 1; x >= 0; x--) {
                    if (arr[x] < arr[j]) {
                        System.out.print((x + 1) + " ");
                        found = true;
                        break; 
                    }
                }
                if (!found) { 
                    System.out.print("0 ");
                }
            }
        }
    }
}