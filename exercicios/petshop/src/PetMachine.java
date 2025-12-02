public class PetMachine {

    private boolean clean = true;
    private int water = 30;
    private int shampoo = 10;
    private Pet pet;


    public void takeAShower() {
        if (this.pet == null) {
            System.out.println("Coloque o pet na máquina0 para iniciar o banho!");
            return;
        }

        this.water -= 10;
        this.shampoo -= 2;

        pet.setClean(true);
        System.out.println("O pet " + pet.getName() + " está limpo!");
    }

    public void addWater() {
        if (water == 30) {
            System.out.println("A capacidade de água da máquina está no máximo!");
            return;
        }
        water += 2;
    }

    public void addShampoo() {
        if (shampoo == 10) {
            System.out.println("A capacidade de shampoo da máquina está no máximo!");
            return;
        }
        shampoo += 2;
    }

    public void setPet(Pet pet) {
        if (!this.clean) {
            System.out.println("A máquina está suja. Para colocar um Pet é necessário estár limpa!");
            return;
        }
        if (this.hasPet()) {
            System.out.println("O Pet " + this.pet.getName() + " está na máquina neste momento!");
            return;
        }

        this.pet = pet;
        System.out.println("O pet " + pet.getName() + " está na máquina!");
    }

    public void removePet() {
        this.clean = this.pet.isClean();
        System.out.println("O Pet " + this.pet.getName() + " está limpo!");
        this.pet = null;
    }

    public void wash() {
        this.water -= 10;
        this.shampoo -= 2;
        this.clean = true;
        System.out.println("A máquina está limpa!");
    }

    public int getWater() {
        return this.water;
    }

    public int getShampoo() {
        return this.shampoo;
    }

    public boolean hasPet() {
        return pet != null;
    }

}
