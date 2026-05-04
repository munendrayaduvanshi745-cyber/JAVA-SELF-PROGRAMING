public class array {
    public static void main(String[] args) {
        int arr[] ={10,20,90,45,50,67};
        int sum =0;
         for(int i=0;i<arr.length;i++){
            System.out.println( i+"="+arr[i]);
            sum = sum +arr[i];
            
         }
         int avg = sum / arr.length;
         System.out.println("Average of arrays ="+avg);
    }
    
}
