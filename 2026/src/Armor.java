public class Armor {

    private double blockChance;

    public Armor(double blockChance) {
        this.blockChance = blockChance;
    }

    public boolean block() {
        return Math.random() * 100 < this.blockChance;
    }

    public String toString() {
        return "The block chance of your armor is " + this.blockChance + "%";
    }


}





