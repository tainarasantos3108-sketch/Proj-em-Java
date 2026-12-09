import java.util.Scanner;
public class ValoresIntiero2 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int n1, n2, r;
        System.out.println("Informe o valor de A: ");
        n1 = sc.nextInt();
        System.out.println("Informe o valor de B: ");
        n2 = sc.nextInt();
        if(n1 == n2){
            r = n1+n2;
            System.out.println("A soma de A + B é: " + r);
        }else if(n1 != n2){
            r = n2*n1;
            System.out.println("A multiplicação de A * B é: " + r);
        }else{
            System.out.println("Operação não permitida");
        }
        System.out.println("Fim do programa");
    }
}
