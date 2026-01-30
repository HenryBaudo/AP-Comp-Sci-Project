public class Main {
    public static void main(String[] args) {

        World ColdSudan = new World();
        Weapon Wood_Sword = new Weapon(" Wood Sword",10,-2,-2);
        System.out.println(Wood_Sword);
        Weapon goblin_fists = new Weapon(" Goblin Fists",1,-2,-2);
        Armor Wood_Shield = new Armor (25);
        System.out.println(Wood_Shield);
        Player jude = new Player ("Jude", 100,100,10,5,ColdSudan,Wood_Sword,Wood_Shield );
        System.out.println(jude.getBaseDamage());
        Enemy goblin = new Enemy("Goblin",500, 10,0, ColdSudan, goblin_fists);
        System.out.println(goblin);

        //Set up done

        System.out.println("Welcome to Ucryptus, The Game, here you are the hero trying to save Cold Sudan and will fight scary monsters on the way");
        System.out.println("you can LOOK or ATTACK or ITEM or QUIT");
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        //While loop VV
        while(true){
            String input = scanner.nextLine().trim().toLowerCase();
            if(input.equals("quit")){
                System.out.print("you quit");
                break;
            }

            if(input.equals("look")){
                System.out.print(jude);
            }



            if(input.equals("attack")){
                int a1 = jude.getBaseDamage();
                int a2 = goblin.getBaseDamage();
                System.out.println("You have found a goblin. You hit him for " + a1);
                goblin.takeDamage(a1); // this is where jude attacked the goblin
                if (goblin.getHP() <= 0) {
                    System.out.print("you win!");
                    break;

                }
                System.out.println("The goblin hits you for " + a2);
                jude.takeDamage(a2);
                System.out.println("You have " + jude.getHP() + "HP left");
                if (jude.getHP() <= 0) {
                    System.out.print("you lose!");
                    break;

                }

            }






        }

    }
}