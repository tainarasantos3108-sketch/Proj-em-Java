import java.util.Scanner;
public class OperacaoNot {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um valor inteiro: ");
        int v1 = scanner.nextInt();
        String bi1 = Integer.toBinaryString(v1);

        int resultado = ~v1;
        String biResultado = Integer.toBinaryString(resultado);
        System.out.println("Resultado da operação NOT (~): " + resultado + " Representação em Binário: " + biResultado);
    }
}
