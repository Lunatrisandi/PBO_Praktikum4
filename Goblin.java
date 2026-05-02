// Goblin.java
public class Goblin extends Monster {

    // Constructor Goblin memanggil super()
    public Goblin(String name, int baseHp) {
        super(name, baseHp); // memanggil constructor Monster
    }

    @Override
    public void monsterSound() {
        System.out.println("Kikikik! Goblin mengendap-endap!");
    }
}

