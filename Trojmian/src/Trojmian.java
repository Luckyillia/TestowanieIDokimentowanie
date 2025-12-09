public class Trojmian {
    private final double a;
    private final double b;
    private final double c;
    private final double delta;

    public Trojmian(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.delta = Math.pow(b,2)-4*a*c;
    }
    public Trojmian() {
        this.a = 1.0;
        this.b = 1.0;
        this.c = 1.0;
        this.delta = Math.pow(b,2)-4*a*c;
    }

    @Override
    public String toString() {
        String sb = "";

        if (a != 0) {
            if (a == -1) sb += "-x^2";
            else if (a == 1) sb += "x^2";
            else sb += (int)a+"x^2";
        }

        if (b != 0) {
            if (sb.length() > 0) sb += (b > 0 ? " + " : " - ");
            if (Math.abs(b) == 1) sb += "x";
            else sb += Math.abs((int)b)+"x";
        }

        if (c != 0) {
            if (sb.length() > 0) sb += (c > 0 ? " + " : " - ");
            sb += Math.abs((int)c);
        }

        if (sb.length() == 0) {
            return "0";
        }

        return sb;
    }

    public double delta(){
        return delta;
    }
    public int ileRozwiazan(){
        if(delta > 0) return 2;
        if(delta == 0) return 1;
        return 0;
    }
    public double x1(){
        try{
            if(delta < 0){
                throw new RuntimeException();
            }else if(delta == 0){
                return -b/(2*a);
            }else {
                return (-b + Math.sqrt(delta)) / (2 * a);
            }
        }catch (RuntimeException e){
            System.out.println("Nie ma miejsc zerowych");
        }
        return 0;
    }
    public double x2(){
        try{
            int ile = ileRozwiazan();
            if(ile == 0){
                throw new RuntimeException();
            }else if(ile == 1){
                return -b/(2*a);
            }else {
                return (-b - Math.sqrt(delta)) / (2 * a);
            }
        }catch (RuntimeException e){
            System.out.println("Nie ma miejsc zerowych");
        }
        return 0;
    }
}
