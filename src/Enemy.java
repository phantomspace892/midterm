public class Enemy {
    public int health;
    public int cash;
    public String name;

    public Enemy(int health, int cash, String name) {
        this.health = health;
        this.cash = cash;
        this.name = name;
    }

    public Enemy(){
        health = 1;
        cash = 0;
        name = "enemy";
    }

}
