import java.util.*;
public class insert_Element {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the array size");
        int size = sc.nextInt();
        int arr[] = new int[size+1];
        int index;
        int value;
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter the postion");
        index = sc.nextInt();
        System.out.println("enter the new value");
        value =sc.nextInt();
        for(int i= size;i>index;i--){
            arr[i] =arr[i-1];
        }
        arr[index] =value;
        size++;
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }

    }
    
}
