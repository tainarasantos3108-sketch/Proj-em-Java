import java.util.Scanner;
public class ValoresVouF {
    public static void main(String[] args) throws Exception {
        Scanner leia = new Scanner(System.in);


        System.out.println("Digite um valor: ");
        int valor = leia.nextInt();        

        System.out.printf("O valor digitado é acima de 10? %b%n", valor > 10);
        System.out.printf("O valor digitado é menor que 10? %b%n", valor < 10);
        System.out.printf("O valor digitado é igual a 10? %b%n", valor == 10);
        System.out.printf("O valor digitado é diferente de 10? %b%n", valor != 10);
    }

}
