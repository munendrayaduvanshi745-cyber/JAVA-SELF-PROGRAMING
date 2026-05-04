import java.util.*;

public class fibonic_seres {
    public static void main(String[] args) {
         int a = 0;
        int b = 1;
        int c;
        System.out.println("Fibonacci number is: ");

        while (a < 100) {
            System.out.print(a + " ");
            c = a+b;
            a = b;
            b = c;
        }
    }
    
}
