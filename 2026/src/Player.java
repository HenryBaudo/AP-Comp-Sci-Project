public class Player {

    private String name;
    private int maxHP;
    private int attack;
    private int defense;
    private World world;
    private Armor armor;
    private Weapon weapon;
    private int hp = maxHP;
    private int attackDamage;

    public Player(String name, int maxHP, int hp, int attack, int defence, World world, Weapon weapon, Armor armor) {

        this.name = name;
        this.maxHP = maxHP;
        this.attack = attack;
        this.defense = defence;
        this.world = world;
        this.weapon = weapon;
        this.hp = hp;
        this.armor = armor;
        this.attackDamage = attackDamage;
    }

    public int getBaseDamage() {
        attackDamage = (int) (10 * weapon.getAttack() * (Math.random() + 1));

        return attackDamage;
    }

    public String toString() {
        return this.name + " is in the world of " + world + " and his HP is " + this.hp;
    }

    public void takeDamage(int damage) {
        this.hp -= damage;
    }
    public int getHP(){
        return hp;
    }
}


