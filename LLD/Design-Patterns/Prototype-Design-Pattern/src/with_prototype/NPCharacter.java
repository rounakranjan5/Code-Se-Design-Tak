package with_prototype;

public class NPCharacter implements Clonable{

    public String name;
    public int health;
    public int attack;
    public int defense;

    public NPCharacter(String name, int health, int attack, int defense) {
        this.name = name;
        this.health = health;
        this.attack = attack;
        this.defense = defense;
        System.out.println("setting up template NPC' "+name+"'");
    }

    public NPCharacter(NPCharacter other){
        name=other.name;
        health=other.health;
        attack=other.attack;
        defense=other.defense;
        System.out.println("Cloning NPC '"+name+"'");
    }

    @Override
    public Clonable clone() {
        return new NPCharacter(this);
    }

    public void describe(){
        System.out.println("""
                NPC %s [HP: %d, ATK : %d, DEF: %d]
                """.formatted(name,health,attack,defense));
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }
}
