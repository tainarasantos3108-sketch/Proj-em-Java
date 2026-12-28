public class PetMachine {
    
    private boolean clean;

    private int water;

    private int shampoo;

    private Pet pet;

    public PetMachine(){
        
    }

    public void takerShowerInPet(){
        if(this.pet == null){
            System.out.println("Coloque o pet na máquina para iniciar o banho.");
            return;
        }
        this.water-= 10;
        this.shampoo-= 2;
        pet.setClean(true);
        System.out.println("O pet " + pet.getName() + " está limpo!");
    }

    public void addWater(){
        if(water == 30){
            System.out.println("A capacidade máxima de água foi atingida.");
            return;
        }
        water+=2;
    }

    public void addShampoo(){
        if(shampoo == 10){
            System.out.println("A capacidade máxima de sabão foi atingida.");
            return;
        }
        shampoo+=2;
    }

    public int getWater() {
        return water;
    }

    public int getShampoo() {
        return shampoo;
    }

    public boolean hasPet() {
        return pet != null;
    }

    public void setPet(Pet pet) {
        if(this.clean){
            System.out.println("A máquina precisa ser limpa antes de colocar outro pet.");
            return;
        }
        if(hasPet()){
            System.out.println("O pet " + this.pet.getName() + " já está na máquina. Retire-o antes de colocar outro pet.");
            return;
        }
        this.pet = pet;
        System.out.println("O pet " + pet.getName() + " foi colocado na máquina");
    }

    public void removePet() {
        this.clean = this.pet.isClean();
        System.out.println("O pet "+ this.pet.getName() + " esta limpo e foi retirado da máquina.");
        this.pet = null;
    }

    public void wash(){
         this.water-= 10;
        this.shampoo-= 2;
        this.clean = false;
        System.out.println("A máquina foi limpa!");
    }
}