import java.util.Scanner;
public class OperacaoAND {
    public static void main(String[] args) throws Exception {
        // Cria um objeto para ler valores digitados pelo usuário no terminal.
        Scanner scanner = new Scanner(System.in);

        // Solicita e lê o primeiro valor inteiro.
        System.out.print("Digite o primeiro valor inteiro: ");
        int v1 = scanner.nextInt();

        // Converte o primeiro valor inteiro para sua representação binária.
        String bi1 = Integer.toBinaryString(v1);
        System.out.println("Valor Inteiro: " + v1 + " Representação em Binário: " + bi1);

        // Solicita e lê o segundo valor inteiro.
        System.out.print("Digite o segundo valor inteiro: ");
        int v2 = scanner.nextInt();

        // Converte o segundo valor inteiro para sua representação binária.
        String bi2 = Integer.toBinaryString(v2);
        System.out.println("Valor Inteiro: " + v2 + " Representação em Binário: " + bi2);

        // Aplica a operação bit a bit AND (&) aos dois valores inteiros.
        int r = v1 & v2;

        // Converte o resultado da operação AND para sua representação binária.
        String biR = Integer.toBinaryString(r);
        System.out.println("Resultado da operação AND (&): " + r + " Representação em Binário: " + biR);
        scanner.close();
    }
}
