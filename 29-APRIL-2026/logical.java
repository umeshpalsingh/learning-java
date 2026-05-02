public class logical {
    public static void main(String[] args) {
        
        int x = 5; 
        int y = 7;
        int a = 7;
        int b = 9;

        boolean result = x < y && a < b;

        boolean z = x > y || a > b || b > x;

        System.err.println(!result);

        System.out.println(z);
    }
}
