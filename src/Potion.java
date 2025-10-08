public class Potion extends Item{
    public int cost;
    public int gainedhealth;

    public Potion (int cost, int gainedhealth) {
        this.cost = cost;
        this.gainedhealth = gainedhealth;
    }
    public Potion(){
        cost = 75;
        gainedhealth = 100;
    }
}
