// Monster.java
public class Monster {
    protected String name;
    protected int baseHp;

    // Constructor untuk menset name dan baseHp
    public Monster(String name, int baseHp) {
        this.name = name;
        this.baseHp = baseHp;
    }

    // Method default suara monster
    public void monsterSound() {
        System.out.println("Grooaarr! Monster mendekat!");
    }
}
