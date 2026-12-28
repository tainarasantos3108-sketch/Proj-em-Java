import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
     Scanner scanner = new Scanner(System.in);
     String codidoInformado = scanner.nextLine();
     String codigoEsperado = scanner.nextLine();

     boolean iguais = codidoInformado.equals(codigoEsperado);
     if (iguais) {
        System.out.println("Código correto");
     } else {
        System.out.println("Código incorreto");
     }
     scanner.close();
    }
}
