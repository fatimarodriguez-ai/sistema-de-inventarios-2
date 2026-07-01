public class SafeArray {
    private int[] arreglo;
    private int inferior;
    private int superior;
    // Constructor con limite inferior y superior
    public SafeArray(int inf, int sup) {
        if (inf > sup) {
            System.out.println("Error: limite inferior mayor que superior");
            System.exit(1);
        }
        inferior = inf;
        superior = sup;
        int tamaño = sup - inf + 1;
        arreglo = new int[tamaño];
    }
    // Guardar valor en el arreglo
    public void set(int indice, int valor) {
        if (indice < inferior || indice > superior) {
            System.out.println("Error: indice " + indice + " fuera de limites [" + inferior + "-" + superior + "]");
            System.exit(1);
        }
        arreglo[indice - inferior] = valor;
    }
    // Obtener valor del arreglo
    public int get(int indice) {
        if (indice < inferior || indice > superior) {
            System.out.println("Error: indice " + indice + " fuera de limites [" + inferior + "-" + superior + "]");
            System.exit(1);
        }
        return arreglo[indice - inferior];
    }
    // Mostrar el arreglo
    public void display() {
        for (int i = inferior; i <= superior; i++) {
            System.out.println("arreglo[" + i + "] = " + get(i));
        }
    }
    public static void main(String[] args) {
        // Crear arreglo con indices de 100 a 200
        SafeArray arr = new SafeArray(100, 200);
        System.out.println("Arreglo creado con indices del 100 al 200");
        // Guardar valores
        arr.set(100, 5);
        arr.set(150, 10);
        arr.set(200, 15);
        // Mostrar valores
        System.out.println("\nValores guardados:");
        System.out.println("arr[100] = " + arr.get(100));
        System.out.println("arr[150] = " + arr.get(150));
        System.out.println("arr[200] = " + arr.get(200));
        // Probar indice fuera de limite
        System.out.println("\nProbando indice 250 (fuera de limite):");
        arr.get(250);
    }
}