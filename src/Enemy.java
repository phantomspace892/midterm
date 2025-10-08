public class Enemy extends Character{
    public int health;
    public int cash;
    public String name;
    public int defense;

    public Enemy(int health, int cash, String name, int defense) {
        this.health = health;
        this.cash = cash;
        this.name = name;
        this.defense = defense;
    }

    public Enemy(){
        health = 1;
        cash = 0;
        defense = 0;
        name = "enemy";
    }

}
