public class Time3 {
    private int h, m, s;
    public Time3(int h, int m, int s) {
        this.h = h;
        this.m = m;
        this.s = s;
    }
    // Restar dos tiempos (t1.restar(t2))
    public Time3 restar(Time3 t2) {
        int total1 = (h * 3600) + (m * 60) + s;
        int total2 = (t2.h * 3600) + (t2.m * 60) + t2.s;
        int diferencia = total1 - total2;
        if (diferencia < 0) {
            System.out.println("Error: no se puede restar un tiempo mayor");
            System.exit(1);
        }
        int nh = diferencia / 3600;
        int nm = (diferencia % 3600) / 60;
        int ns = diferencia % 60;

        return new Time3(nh, nm, ns);
    }
    // Multiplicar tiempo por un float (t.multiplicar(2.5))
    public Time3 multiplicar(float num) {
        int totalSegundos = (int)((h * 3600 + m * 60 + s) * num);

        int nh = totalSegundos / 3600;
        int nm = (totalSegundos % 3600) / 60;
        int ns = totalSegundos % 60;

        return new Time3(nh, nm, ns);
    }
    public void display() {
        System.out.println(h + ":" + m + ":" + s);
    }
    public static void main(String[] args) {
        Time3 t1 = new Time3(2, 30, 0);
        Time3 t2 = new Time3(1, 15, 0);
        Time3 t3;

        System.out.print("t1 = "); t1.display();
        System.out.print("t2 = "); t2.display();

        // Resta
        t3 = t1.restar(t2);
        System.out.print("t1 - t2 = "); t3.display();

        // Multiplicacion
        t3 = t1.multiplicar(2.5f);
        System.out.print("t1 * 2.5 = "); t3.display();
    }
}