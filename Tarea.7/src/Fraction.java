import java.util.Scanner;

public class Fraction {
    private int n, d;

    public Fraction(int n, int d) {
        this.n = n;
        this.d = d;
        simplificar();
    }

    private void simplificar() {
        int a = Math.abs(n);
        int b = Math.abs(d);

        if (b == 0) { System.out.println("Error"); System.exit(1); }
        if (a == 0) { n = 0; d = 1; return; }

        // Buscar el MCD
        int mcd = 1;
        for (int i = 1; i <= a && i <= b; i++) {
            if (a % i == 0 && b % i == 0) mcd = i;
        }

        n = n / mcd;
        d = d / mcd;
        if (d < 0) { n = -n; d = -d; }
    }

    public Fraction sumar(Fraction f) { return new Fraction(n*f.d + f.n*d, d*f.d); }
    public Fraction restar(Fraction f) { return new Fraction(n*f.d - f.n*d, d*f.d); }
    public Fraction multi(Fraction f) { return new Fraction(n*f.n, d*f.d); }
    public Fraction div(Fraction f) { return new Fraction(n*f.d, d*f.n); }
    public boolean igual(Fraction f) { return n == f.n && d == f.d; }

    public void mostrar() { System.out.print(n + "/" + d); }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("\nF1: ");
            String[] a = sc.next().split("/");
            Fraction f1 = new Fraction(Integer.parseInt(a[0]), Integer.parseInt(a[1]));

            System.out.print("Operador: ");
            String op = sc.next();

            System.out.print("F2: ");
            String[] b = sc.next().split("/");
            Fraction f2 = new Fraction(Integer.parseInt(b[0]), Integer.parseInt(b[1]));

            Fraction salir = new Fraction(0,1);
            if (f1.igual(salir) && f2.igual(salir)) break;

            Fraction r = null;
            if (op.equals("+")) r = f1.sumar(f2);
            else if (op.equals("-")) r = f1.restar(f2);
            else if (op.equals("*")) r = f1.multi(f2);
            else r = f1.div(f2);

            f1.mostrar(); System.out.print(" " + op + " ");
            f2.mostrar(); System.out.print(" = ");
            r.mostrar(); System.out.println();
        }
        System.out.println("Adios!");
        sc.close();
    }
}