public class Polar {
    private double radio;
    private double angulo;
    // Constructor
    public Polar(double r, double a) {
        radio = r;
        angulo = a;
    }
    // Sumar dos coordenadas polares
    public Polar sumar(Polar p2) {
        // Convertir primero a coordenadas rectangulares (X, Y)
        double x1 = radio * Math.cos(angulo);
        double y1 = radio * Math.sin(angulo);
        double x2 = p2.radio * Math.cos(p2.angulo);
        double y2 = p2.radio * Math.sin(p2.angulo);
        // Sumar las coordenadas rectangulares
        double x = x1 + x2;
        double y = y1 + y2;
        // Convertir el resultado de vuelta a polar
        double r = Math.sqrt(x * x + y * y);
        double a = Math.atan2(y, x);
        return new Polar(r, a);
    }
    // Mostrar coordenadas polares
    public void display() {
        System.out.printf("(%.2f , %.2f radianes)", radio, angulo);
    }
    public static void main(String[] args) {
        Polar p1 = new Polar(5, 0.9273);
        Polar p2 = new Polar(3, 1.5708);
        System.out.print("P1 = "); p1.display();
        System.out.println();
        System.out.print("P2 = "); p2.display();
        System.out.println();
        Polar p3 = p1.sumar(p2);
        System.out.print("P1 + P2 = "); p3.display();
        System.out.println();
    }
}