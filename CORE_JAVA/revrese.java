import java.util.*;
public class revrese {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        int rev = 0 ;
        int rem;
        num = sc.nextInt();
        for(int i=0;i<=num;i++){
            rem = num %10;
            rev = rev * 10 + rem;
        }
        System.out.println("rve"+rev);
        
    }
}
