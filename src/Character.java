public class Character {
    public int health;
    public int cash;
    public String name;
    public int attack;
    public int defense;


    public int getHealth() {
        return health;
    }
    public void takeDamage(int damage) {
        this.health -= damage;
    }
    public boolean isAlive() {
        return health > 0;
    }

    public int calculateDamage(Character target) {
        int damageDealt = Math.max(0, attack - defense);
        return damageDealt;
    }
    public void attack(Character target) {
        int damage = calculateDamage(target);
        target.takeDamage(damage);
        System.out.println(this.name + " attacks " + target.name() + " for " + damage + " damage!");
    }
}
