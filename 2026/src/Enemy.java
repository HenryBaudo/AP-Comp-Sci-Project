public class Enemy {

    private String name;
    private int maxHP;
    private int hp;
    private int attack;
    private int defense;
    private World world;
    private Weapon weapon;
    int attackDamage;

    public int getBaseDamage(){
        attackDamage = (int)(10 * weapon.getAttack() * (Math.random()+1));
        return attackDamage;
    }
    public Enemy (String name, int maxHP, int attack, int defence, World world, Weapon weapon) {

        this.name = name;
        this.maxHP = maxHP;
        this.hp = maxHP;
        this.attack = attack;
        this.defense = defence;
        this.world = world;
        this.weapon = weapon;
    }

    public void takeDamage(int damage){
        this.hp -= damage;
    }

    public int getHP(){
       return hp;
    }
    public String toString() {
        return "This enemy is a " + this.name + " and his HP is " + this.maxHP;
    }


}