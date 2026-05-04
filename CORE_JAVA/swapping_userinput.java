import java.util.Scanner;
public class swapping_userinput {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int x , y , temp;
       System.out.println("Enter first number:= ");
       x = sc.nextInt();
       System.out.println(" Enter Second number");
        y = sc.nextInt();
        // Before swapping of two numbers.
        System.out.println("x: = "+x);
        System.out.println("y: ="+y);
        
        temp = x;
        x = y;
        y = temp;

        //  after swapping of two numbers.

        System.out.println("x: = \n y: = "+x+  "and"  +y);
         
        
    }
    
}
