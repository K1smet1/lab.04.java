Faza 1

public class PrePostWarmup {
    public static void main(String[] args) {
        int x = 5;
        System.out.println(x++); // printon 5, pastaj x bëhet 6
        System.out.println(++x); // x bëhet 7, printon 7
        System.out.println(x--); // printon 7, pastaj x bëhet 6
        System.out.println(--x); // x bëhet 5, printon 5

        int y = x++ + ++x; // y = 5 + 7 = 12, x bëhet 7
        System.out.println("x final = " + x); // 7
        System.out.println("y = " + y); // 12
    }
}
