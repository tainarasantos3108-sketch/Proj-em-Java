import java.util.Scanner;
public class SucessoreAntecessor {
    public static void main(String[] args) throws Exception {
        Scanner leia = new Scanner(System.in);
        int n;

        System.out.println("Informe um valor para descorbri o \nseu sucessor e o antecessor: ");
        n = leia.nextInt();

        System.out.println("O Sucessor de " +n+ " é: " +(n+1));//Informa o sucessor do número informado
        System.out.println("\nO Antecessor de "+n+" é : "+(n-1));//Informa o antecessor do número informado
        leia.close();
    }
}
