public class bMoney {
    private double m;

    public bMoney() { m = 0; }
    public bMoney(double d) { m = d; }
    public bMoney(String s) { m = Double.parseDouble(s.replace("$", "").replace(",", "")); }

    public bMoney sumar(bMoney b) { return new bMoney(m + b.m); }
    public bMoney restar(bMoney b) { return new bMoney(m - b.m); }
    public bMoney multi(double n) { return new bMoney(m * n); }
    public double dividir(bMoney b) { return m / b.m; }
    public bMoney dividir(double n) { return new bMoney(m / n); }

    public void mostrar() { System.out.print("$" + String.format("%.2f", m)); }

    public static void main(String[] args) {
        bMoney precio = new bMoney("$19.95");
        bMoney total = new bMoney("$399.00");

        System.out.print("Precio: "); precio.mostrar(); System.out.println();
        System.out.print("Total: "); total.mostrar(); System.out.println();

        bMoney suma = precio.sumar(precio);
        System.out.print("Precio + Precio = "); suma.mostrar(); System.out.println();

        bMoney resta = total.restar(precio);
        System.out.print("Total - Precio = "); resta.mostrar(); System.out.println();

        bMoney multi = precio.multi(20);
        System.out.print("Precio * 20 = "); multi.mostrar(); System.out.println();

        double division = total.dividir(precio);
        System.out.println("Total / Precio = " + division + " articulos");

        bMoney division2 = total.dividir(20);
        System.out.print("Total / 20 = "); division2.mostrar(); System.out.println();
    }
}