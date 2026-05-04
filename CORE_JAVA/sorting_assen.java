import java.util.*;
public class sorting_assen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];
        int temp;
        System.out.println("enter arrays elements");
        for(int i=0;i<5;i++){
            arr[i] = sc.nextInt();

        }
        System.out.println("after the sorting the values are");
        for(int i=0;i<5;i++){
            for(int j=i+1;j<5;j++){
                if(arr[i] > arr[j]){
                    temp  = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;

                }
            }

           }
        for(int i=0;i<5;i++){
           System.out.print(arr[i]+" "); }
    }
}