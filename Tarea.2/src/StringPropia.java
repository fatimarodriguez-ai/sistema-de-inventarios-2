public class StringPropia {
    private String texto;
    public StringPropia(String t) {
        texto = t;
    }
    // Simula el operador +=
    public StringPropia concatenar(StringPropia s2) {
        texto = texto + s2.texto;
        return this;
    }
    public void display() {
        System.out.println(texto);
    }
    public static void main(String[] args) {
        StringPropia s1 = new StringPropia("7");
        StringPropia s2 = new StringPropia("3");
        StringPropia s3;
        s1.concatenar(s2);  // s1 += s2
        s3 = s1.concatenar(s2);  // s3 = s1 += s2
        System.out.print("s1 = ");
        s1.display();
        System.out.print("s3 = ");
        s3.display();
    }
}