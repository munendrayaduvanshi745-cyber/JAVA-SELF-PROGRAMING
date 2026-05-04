public class duplicate {
    public static void main(String[] args) {

        int arr[] = {1, 2, 3, 2, 4, 3, 5};

        for(int i = 0; i < arr.length; i++) {

            int j;
            for(j = 0; j < i; j++) {
                if(arr[i] == arr[j]) {
                    break;
                }
            }

            if(i == j) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}