public class Main {
    public static void main(String[] args) {

        // Create character
        Character hero = new Character(100, 50);

        // Reduce stamina
        hero.swingSword();
        hero.swingSword();
        hero.swingSword();
        hero.swingSword();
        hero.swingSword();

        // Reduce health
        hero.takeDamage(30);
        hero.takeDamage(50);
        hero.takeDamage(20);

        // Rest
        hero.rest();

        // Final state
        System.out.println(
                "Character's health: " + hero.getHealth() +
                        ", stamina: " + hero.getStamina() + "."
        );
    }
}
