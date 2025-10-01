Faza 3

public class MixPrePostShorthand {
    public static void main(String[] args) {
        int k = 3;
        int r = ++k * 2 + k++ - 1; // ++k = 4 → 4*2=8, k++=4 → -1 → r=11, k=5
        System.out.println("k = " + k); // 5
        System.out.println("r = " + r); // 11

        int m = 8;
        m += ++k; // k=6 → m=14
        m *= k--; // m=14*6=84, k=5
        System.out.println("m = " + m); // 84
        System.out.println("k = " + k); // 5

        int t1 = 10 + ++k * 2; // k=6 → t1=10+12=22
        int t2 = (10 + ++k) * 2; // k=7 → t2=(10+7)*2=34
        System.out.println("t1 = " + t1);
        System.out.println("t2 = " + t2);
    }
}
