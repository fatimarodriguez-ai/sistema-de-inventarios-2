public class Time2 {
    private int h, m, s;
    public Time2(int h, int m, int s) {
        this.h = h; this.m = m; this.s = s;
    }
    public void incrementar() {
        s++;
        if (s == 60) { s = 0; m++; }
        if (m == 60) { m = 0; h++; }
    }
    public Time2 incrementarPost() {
        Time2 temp = new Time2(h, m, s);
        s++;
        if (s == 60) { s = 0; m++; }
        if (m == 60) { m = 0; h++; }
        return temp;
    }
    public void decrementar() {
        s--;
        if (s == -1) { s = 59; m--; }
        if (m == -1) { m = 59; h--; }
    }
    public Time2 decrementarPost() {
        Time2 temp = new Time2(h, m, s);
        s--;
        if (s == -1) { s = 59; m--; }
        if (m == -1) { m = 59; h--; }
        return temp;
    }
    public void display() {
        System.out.println(h + ":" + m + ":" + s);
    }
    public static void main(String[] args) {
        Time2 t = new Time2(1, 30, 45);
        System.out.print("t = "); t.display();
        t.incrementar();
        System.out.print("++t = "); t.display();

        Time2 viejo = t.incrementarPost();
        System.out.print("t++ devolvio: "); viejo.display();
        System.out.print("t quedo: "); t.display();

        t.decrementar();
        System.out.print("--t = "); t.display();

        viejo = t.decrementarPost();
        System.out.print("t-- devolvio: "); viejo.display();
        System.out.print("t quedo: "); t.display();
    }
}