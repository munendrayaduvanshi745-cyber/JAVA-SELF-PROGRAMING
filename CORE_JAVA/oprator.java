import java.util.*;
public class oprator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int divi , divd , rem;
        System.out.println("enter divison number: ");
        divi = sc.nextInt();

        System.out.println("enter dividient number: ");
        divd = sc.nextInt();

        int qut = (divd / divi);
        rem = (divd % divi);

        System.out.println("qutiont"+qut);
        System.out.println("reminder"+rem);

        
        
    }
}