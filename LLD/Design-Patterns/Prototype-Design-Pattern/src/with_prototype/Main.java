package with_prototype;

public class Main {

    public static void main(String[] args) {
        NPCharacter alien=new NPCharacter("alien",22,3,4);

        alien.describe();

        NPCharacter powerfulAlien=(NPCharacter) alien.clone();
        powerfulAlien.describe();

        System.out.println("initiating powers to the powerful NPC alien");

        powerfulAlien.setAttack(5);
        powerfulAlien.setDefense(5);
        powerfulAlien.setHealth(99);
        powerfulAlien.setName("PowerFul Alien");

        powerfulAlien.describe();
    }

}
