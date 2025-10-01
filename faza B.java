Faza 2

public class ShorthandBasics {
    public static void main(String[] args) {
        int a = 10;
        a += 5; System.out.println("a = " + a); // 15
        a *= 2; System.out.println("a = " + a); // 30
        a -= 4; System.out.println("a = " + a); // 26
        a /= 2; System.out.println("a = " + a); // 13
        a %= 3; System.out.println("a = " + a); // 1

        String s = "Bileta: ";
        int n = 3;
        s += n;
        System.out.println(s); // Bileta: 3

        int p = 5;
        p /= 2;
        System.out.println("p = " + p); // 2

        double q = 5;
        q /= 2;
        System.out.println("q = " + q); // 2.5
    }
}
