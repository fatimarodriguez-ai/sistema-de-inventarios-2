class Perro {
    String nombre;
    String raza;
    int edad;

    // Constructor
    public Perro(String nombre, String raza, int edad) {
        this.nombre = nombre;
        this.raza = raza;
        this.edad = edad;
    }

    public void ladrar() {
        System.out.println("Guau!");
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Raza: " + raza);
        System.out.println("Edad: " + edad + " años");
    }
}

public class Main {
    public static void main(String[] args) {
        Perro chucho1 = new Perro("Canelita", "Shitzu", 4);
        Perro chucho2 = new Perro("Max", "Pastor Aleman", 5);

        System.out.println("-- Datos del primer perro --");
        chucho1.mostrarDatos();
        chucho1.ladrar();

        System.out.println("-- Datos del segundo perro --");
        chucho2.mostrarDatos();
        chucho2.ladrar();
    }
}