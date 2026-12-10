
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine().trim());
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int[] arr = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
    
        int[] stack = new int[n + 1];
        int top = 0; 
        
        StringBuilder sb = new StringBuilder();
        
        for (int i = 1; i <= n; i++) {
            
            while (top > 0 && arr[stack[top]] >= arr[i]) {
                top--;
            }
            
 
            if (top == 0) {
                sb.append(0);
            } else {
                sb.append(stack[top]);
            }
            
            if (i < n) {
                sb.append(" ");
            }
            
         
            stack[++top] = i;
        }
        
        System.out.println(sb.toString());
    }
}