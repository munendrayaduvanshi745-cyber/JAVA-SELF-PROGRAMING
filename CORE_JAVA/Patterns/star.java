package Patterns;

public class star {
    public static void main(String[] args) {
        for(int i=0;i<=4;i++){
            for(int space=0;space<=i;space++){
                System.out.print(" ");
            }
            for(int j=4;j>=i;j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
