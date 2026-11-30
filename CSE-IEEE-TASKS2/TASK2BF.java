
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        boolean allUpper = true;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) >= 'a' && s.charAt(i) <= 'z') {
                allUpper = false;
            }
        }

        boolean firstLowerRestUpper = true;
        if (s.charAt(0) >= 'A' && s.charAt(0) <= 'Z') {
            firstLowerRestUpper = false;
        }
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) >= 'a' && s.charAt(i) <= 'z') {
                firstLowerRestUpper = false;
            }
        }

        if (allUpper || firstLowerRestUpper) {
            String ans = "";
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c >= 'A' && c <= 'Z') {
                    ans += (char) (c + 32);
                } else {
                    ans += (char) (c - 32); 
                }
            }
            System.out.println(ans);
        } else {
            System.out.println(s);
        }
    }
}