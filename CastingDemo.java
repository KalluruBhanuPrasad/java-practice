public class CastingDemo {
    public static void main(String[] args) {
        int x = 7;
        double y = x;        // widening (int -> double)
        int z = (int) 7.9;   // narrowing (double -> int)
        System.out.println(y); // 7.0
        System.out.println(z); // 7
    }
}
