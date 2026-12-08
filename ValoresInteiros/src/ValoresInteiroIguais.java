import java.util.Scanner;
public class ValoresInteiroIguais {
    public static void main(String[] args) throws Exception {
            Scanner leia = new Scanner(System.in);
        int n1, n2;
        System.out.println("Informa um valor A:");
        n1 = leia.nextInt();
        System.out.println("Informa um valor B:");
        n2 = leia.nextInt();
        if(n1 == n2 && n1+n2>0){
            System.out.println("Os valores são iguais soma deles é  : "+(n1+n2));

        }else{
            System.out.println("Os valores não são iguais! Operação não será realizada.");
        }
        leia.close();
    }
}
