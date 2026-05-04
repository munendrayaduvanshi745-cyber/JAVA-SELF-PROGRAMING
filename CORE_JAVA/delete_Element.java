import java.util.*;
public class delete_Element {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the size of array");
    int size = sc.nextInt();
    int arr[] = new int[size];
    System.out.println("enter the array value");
    for(int i=0;i<size;i++){
        arr[i]=sc.nextInt();
    }
    int index = sc.nextInt();
    for(int i=index;i<size-1;i++){
        arr[i] =arr[i+1];
    }
    size--;
    for(int i=0;i<size;i++){
        System.out.println(arr[i]);
    }
  }  
}
