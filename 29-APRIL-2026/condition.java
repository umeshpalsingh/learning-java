public class condition {
    public static void main(String[] args) {
        int x = 20;
        int y = 10;
        int z = 25;

        if (x > y && x > z) {
            System.err.println(x);
        } else if (y > x && y > z) {
            System.err.println(y);
        } else {
            System.err.println(z);
        }


    } 
}
