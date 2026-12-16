import java.util.Scanner;
public class OperacaoUnsignedRighShift {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um valor inteiro valido (0 a 31): ");
        int v1 = scanner.nextInt();
        String bi1 = Integer.toBinaryString(v1);

        System.out.print("Digite um segundo valor valido (0 a 31): ");
        int v2 = scanner.nextInt();
        String bi2 = Integer.toBinaryString(v2);
        int resultado = v1 >>> v2;
        String biResultado = Integer.toBinaryString(resultado);
        System.out.println("Resultado da operação Unsigned Right Shift (>>>): " + resultado + " Representação em Binário: " + biResultado);
        scanner.close();
         System.out.println("Fim da operação Unsigned Right Shift (>>>).");
    }
}
