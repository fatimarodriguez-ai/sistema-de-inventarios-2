public class Int {
    private int valor;
    public Int(int v) { valor = v; }
    private Int operar(Int i2, String op) {
        long r = 0;
        if (op.equals("+")) r = (long)valor + (long)i2.valor;
        if (op.equals("-")) r = (long)valor - (long)i2.valor;
        if (op.equals("*")) r = (long)valor * (long)i2.valor;
        if (op.equals("/")) {
            if (i2.valor == 0) { System.out.println("Error: division entre cero"); System.exit(1); }
            r = (long)valor / (long)i2.valor;
        }
        if (r > 2147483647 || r < -2147483648) {
            System.out.println("Error de desbordamiento en " + op);
            System.exit(1);
        }
        return new Int((int)r);
    }
    public Int sumar(Int i2) { return operar(i2, "+"); }
    public Int restar(Int i2) { return operar(i2, "-"); }
    public Int multiplicar(Int i2) { return operar(i2, "*"); }
    public Int dividir(Int i2) { return operar(i2, "/"); }
    public void display() { System.out.println(valor); }
    public static void main(String[] args) {
        Int a = new Int(2000000000);
        Int b = new Int(2000000000);
        System.out.print("a = "); a.display();
        System.out.print("b = "); b.display();
        System.out.println("Suma: "); a.sumar(b).display();
    }
}