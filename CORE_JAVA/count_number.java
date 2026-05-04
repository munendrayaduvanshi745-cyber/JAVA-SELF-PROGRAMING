import java.util.*;
public class count_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the count values =");
        int num;
        num = sc.nextInt();
        int count=0;
        for(int n=num;n>0;n=n/10){
            count++;
        }
        if(num == 0){
            count =1;
        }

        System.out.println("Total number of digits enter by user are ="+count);
        
    }
}
