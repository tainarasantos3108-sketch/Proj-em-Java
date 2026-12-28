import java.util.Scanner;

public class AppPet {

    private final static Scanner sc = new Scanner(System.in);

    private final static PetMachine petMAchine = new PetMachine();
    public static void main(String[] args) throws Exception {
        var option = -1;
        System.out.println("Bem-vindo à máquina de banho para pets!");
        

        do{
            System.out.println("Escola uma das opções:");
            System.out.println("1 - Banhar o pet");
            System.out.println("2 - Adicionar água");
            System.out.println("3 - Adicionar shampoo");
            System.out.println("4 - Verificar água da máquina");
            System.out.println("5 - Verificar shampoo da máquina");
            System.out.println("6 - Verificar se há um pet na máquina");
            System.out.println("7 - Colocar um pet na máquina");
            System.out.println("8 - Retirar o pet da máquina");
            System.out.println("9 - Limpar a máquina");
            System.out.println("0 - Sair");
            option = sc.nextInt();

            switch (option) {
                case 1 -> petMAchine.takerShowerInPet();
                case 2 -> setWater();
                case 3 -> setShampoo();
                case 4 -> verifyWater();
                case 5 -> verifyShampoo();                    
                case 6 -> checkIfHasPetInMachine();
                case 7 -> setPetInPetMachine();
                case 8 -> petMAchine.removePet();
                case 9 -> petMAchine.wash();
                case 0 -> System.exit(option);
                default -> System.out.println("Opção inválida");
            }
        } while (option != 0);
    }


    private static void setWater(){
        System.out.println("Tentando colocar água na máquina");
        petMAchine.addWater();
    }

    private static void setShampoo(){
        System.out.println("Tentando colocar shampoo na máquina");
        petMAchine.addShampoo();
    }

    private static void verifyWater(){
        var amount = petMAchine.getWater();
        System.out.println("A máquina está no momento com "+ amount + " litro(s) de água");
    }


    private static void verifyShampoo(){
        var amount = petMAchine.getShampoo();
        System.out.println("A máquina está no momento com "+ amount + " litro(s) de shampoo");

    }

    private static void checkIfHasPetInMachine(){
        var hasPet = petMAchine.hasPet();
        System.out.println(hasPet ? "Tem um pet na máquina" : "Não tem pet na máquina");
    }

    public static void setPetInPetMachine(){
        String name = "";
        var Pet = new Pet(name);
        while (name == null ||name.isEmpty()){
            System.out.println("Digite o nome do seu pet:");
            name = sc.nextLine();  
        }
        var pet = new Pet(name);              
        petMAchine.setPet(pet);
    }
}