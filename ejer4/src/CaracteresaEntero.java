import java.io.IOException;
public class CaracteresaEntero {
    public static void main(String[] args) throws IOException {
        long numero = 0;
        int contador = 0;

        System.out.print("Ingrese hasta 6 dígitos: ");

        while (contador < 6) {
            int c = System.in.read();

            if (c == 13 || c == 10) break;  

            if (c >= '0' && c <= '9') {
                int digito = c - '0';
                numero = numero * 10 + digito;
                contador++;
                System.out.print((char) c);
            }
        }

        System.out.println("\nNúmero: " + numero);
    }
}