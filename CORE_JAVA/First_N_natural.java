import java.util.*;
public class First_N_natural {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter your number");
        int num=sc.nextInt();
        for(int i=0;i<=num;i++){
            System.out.println("natural numbers"+i);
        }
    }
}
