import java.util.*;
public class check_value {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];
        int count=0;
        int num;
        System.out.println("enter the array value");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("print the array elements");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }
        System.out.println("find the value in array present or not");
        num=sc.nextInt();
        for(int i=0;i<num;i++){
            if(arr[i] == num);
            count++;
        }
        if(count>0){
            System.out.println("value found"+count);
        }
    }
}
