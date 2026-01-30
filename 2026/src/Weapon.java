public class Weapon {
    private int attack;
    private int durability;
    private int maxDurability;
    private String name;


    public Weapon(String name, int attack, int durability, int maxDurability) {
        this.attack = attack;
        this.durability = durability;
        this.maxDurability = maxDurability;
        this.name = name;


    }

    public double getAttack(){
        return attack;
    }

    public String toString() {
        if (maxDurability < 0) {
            return "This weapons is called" + this.name + ". The attack power of this weapons is " + this.attack + " and the durability is infinite";
        } else {
            return "This weapons is called." + this.name + " The attack power of this weapons is " + this.attack + " and the durability is " + this.durability;
        }
    }
}



