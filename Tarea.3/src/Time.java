public class Time {
    private int horas;
    private int minutos;
    private int segundos;
    // Constructor
    public Time(int h, int m, int s) {
        horas = h;
        minutos = m;
        segundos = s;
    }
    // Metodo que remplaza al +
    public Time sumar(Time t2) {
        int totalSegundos = segundos + t2.segundos;
        int totalMinutos = minutos + t2.minutos;
        int totalHoras = horas + t2.horas;
        // Ajustar segundos
        if (totalSegundos >= 60) {
            totalSegundos = totalSegundos - 60;
            totalMinutos++;
        }
        // Ajustar minutos
        if (totalMinutos >= 60) {
            totalMinutos = totalMinutos - 60;
            totalHoras++;
        }
        return new Time(totalHoras, totalMinutos, totalSegundos);
    }
    // Mostrar tiempo
    public void display() {
        System.out.println(horas + ":" + minutos + ":" + segundos);
    }

    public static void main(String[] args) {
        Time t1 = new Time(2, 45, 50);
        Time t2 = new Time(1, 30, 20);
        Time t3;

        System.out.print("t1 = ");
        t1.display();
        System.out.print("t2 = ");
        t2.display();

        t3 = t1.sumar(t2);  // Esto es como t1 + t2

        System.out.print("t1 + t2 = ");
        t3.display();
    }
}