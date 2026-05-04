public class swapping_value {
    public static void main(String[] args) {
        int x =10;
        int y =20;
        // Before swapping 
        System.out.println("x="+x);
        System.out.println("y="+y);
        // after swapping

        x = x + y;
        y = x - y;
        x = x - y;
        System.err.println(x);
        System.out.println(y);



    }
}
