import java.util.Scanner;
public class OperacaoXOR {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o primeiro valor (0 ou 10): ");
        int v1 = scanner.nextInt();
        String bi1 = Integer.toBinaryString(v1);

        System.out.print("Digite o segundo valor (0 ou 10): ");
        int v2 = scanner.nextInt();
        String bi2 = Integer.toBinaryString(v2);
        int resultado = v1 ^ v2;

        String biResultado = Integer.toBinaryString(resultado);
        System.out.println("Resultado da operação XOR (^): " + resultado + " Representação em Binário: " + biResultado);
        scanner.close();
    }
}
