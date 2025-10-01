Faza 5

public class FixTheBugs {
    public static void main(String[] args) {
        int v = 10;
        System.out.println(v++ + ++v); // v++ = 10, ++v = 12 → printon 22, v bëhet 12

        v += 2; // korrigjuar: hiq *;
        v--; // hapësira nuk ka ndikim

        double d = 5;
        d /= 2; // pritshmëria: 2.5

        System.out.println("v = " + v + ", d = " + d);
    }
}
