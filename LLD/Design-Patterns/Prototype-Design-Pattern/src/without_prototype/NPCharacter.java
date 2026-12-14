package without_prototype;

public class NPCharacter {
    public String name;
    public int health;
    public int attack;
    public int defense;

    public NPCharacter(String name, int health, int attack, int defense) {
        this.name = name;
        this.health = health;
        this.attack = attack;
        this.defense = defense;

        System.out.println("""
                creating NPC %s [HP: %d, ATK : %d, DEF: %d]
                """.formatted(name,health,attack,defense));
    }

    public void describe(){
        System.out.println("""
                NPC %s [HP: %d, ATK : %d, DEF: %d]
                """.formatted(name,health,attack,defense));
    }

}
