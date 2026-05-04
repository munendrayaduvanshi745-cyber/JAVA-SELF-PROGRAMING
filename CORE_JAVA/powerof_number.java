import java.util.*;
public class powerof_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num , power , result =1;
        System.out.println("Enter the number");
        num = sc.nextInt();
        System.out.println("enter the power time number");
        power = sc.nextInt();
        for(int i=1;i<=power;i++){
            result = num * result;
        }
        System.out.println("the power of "+num +" is" + result);
    }
}
