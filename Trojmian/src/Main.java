public class Main {
    public static void main(String[] args) {
        Trojmian a = new Trojmian();
        Trojmian b = new Trojmian(2,-9,4);
        System.out.println(a);
        System.out.println(b);
        System.out.println();
        System.out.println("Delta a:"+ a.delta());
        System.out.println("Ile rozwiazan dla a: "+ a.ileRozwiazan());
        System.out.println("X1 a:"+ a.x1());
        System.out.println("X2 a:"+ a.x2());
        System.out.println();
        System.out.println("Delta b:"+ b.delta());
        System.out.println("Ile rozwiazan dla b: "+ b.ileRozwiazan());
        System.out.println("X1 b:"+ b.x1());
        System.out.println("X2 b:"+ b.x2());
    }
}