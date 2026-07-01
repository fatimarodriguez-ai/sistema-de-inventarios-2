class Dron {
    String modelo;
    String bateria;
    String sensores;
    String camara;
    String luces_led;
    double precio;

    // Constructor
    public Dron(String modelo, String bateria, String sensores, String camara, String luces_led, double precio) {
        this.modelo = modelo;
        this.bateria = bateria;
        this.sensores = sensores;
        this.camara = camara;
        this.luces_led = luces_led;
        this.precio = precio;

    }
    //Acciones
    public void volar() {
        System.out.println("El dron " + modelo + " está volando");
    }

    public void aterrizar() {
        System.out.println("El dron " + modelo + " ha aterrizado");
    }

    public void tomarFoto() {
        System.out.println("El dron está tomando una foto con la cámara " + camara);
    }

    public void encenderLuces() {
        System.out.println("Luces LED " + luces_led + " encendidas");
    }

    public void mostrarDatos() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Bateria: " + bateria);
        System.out.println("Sensores: " + sensores);
        System.out.println("Camara: " + camara);
        System.out.println("Luces_led: " + luces_led);
        System.out.println("Precio $: " + precio);
    }
}

public class Main {
    public static void main(String[] args) {
        Dron dron1 = new Dron("Mavic 3", "5000mAh", "Infrarrojos", "4K Ultra HD", "RGB", 1599.99);

        System.out.println("-- Datos del dron --");
        dron1.mostrarDatos();

        System.out.println("\n-- Acciones --");
        dron1.volar();
        dron1.tomarFoto();
        dron1.encenderLuces();
        dron1.aterrizar();
    }
}