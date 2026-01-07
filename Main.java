import java.util.Random;
import java.util.Scanner;
public class Main{
    public static void main(String[] args) //method 
    { //method begin
        Random rand = new Random();
        int xp = 0;
        int[] inventory_count = new int[3];
        inventory_count[0] = 0;
        inventory_count[1] = 0;
        inventory_count[2] = 0;
        Scanner scanner = new Scanner(System.in); //initialize scanner 
        boolean running = true; //initializes loop to break for switch loop 
        while (running) //while loop 
        { //opens while loop
            //options provided 
            System.out.println("=== Welcome ===");
            System.out.println("1. Start");
            System.out.println("2. Quit");
            System.out.print("Choose an option: ");
            String input = scanner.nextLine(); //reads user input 
           
            //switch loop to use scanner input 
            switch (input) 
            { //opens loop 
                case "1": //first choice selected 
                    NAME(scanner, rand, xp, inventory_count); // enter Name menu
                    break;
                case "2": //breaks loop 
                    System.out.println("Exiting the game. Goodbye!"); 
                    running = false;//returns to main menu 
                    break;
                default:
                    System.out.println("Invalid choice. Try again."); //any choice other than "1" or "2"
            }//closes loop
        }//closes loop 

        scanner.close(); //closes scanner 
    }//closes method 

    public static void NAME(Scanner scanner, Random rand, int xp, int[] inventory_count) //enter name menu method 
{ //begin method 
    //displayed to the user 
    System.out.println("===Name===");
    System.out.println("Enter Name:");
    System.out.println("Type Exit To Leave");
   //reads user input 
    String input = scanner.nextLine();
    
    //opens option to send back to start menu 
   if(input.equalsIgnoreCase("Exit")) //if user inputs "exit"
   { //opens if statement 
     System.out.println("Returning...");
   } //closes if statement 
   else //else statement 
   { //opens else statement 
        String name = input;
       mainMenu(scanner, rand, xp, inventory_count, name); // if user selects a name 
   }//closes else statement
}//closes method 
    public static void mainMenu(Scanner scanner, Random rand, int xp, int[] inventory_count, String name) //method sends user to main menu 
    {//opens method 
        while (true) //while loop 
        { //opens while loop 
            //displays options to the user 
            System.out.println("\n=== Main Menu ===");
            System.out.println("1. Explore");
            System.out.println("2. Shop");
            System.out.println("3. Items");
            System.out.println("4. Exit to Welcome Screen");
            System.out.print("Choose an option: ");
            //reads user input 
            String input = scanner.nextLine();

            switch (input) //opens switch statement 
            { //open 
                case "1": //brings user to explore menu 
                    xp = xp + exploreMenu(scanner, name, inventory_count, xp, rand);
                    break;
                case "2": //brings user to shop 
                    Store(input, scanner, rand, xp, inventory_count);
                    break;
                case "3": //brings user to items 
                    Inventory(inventory_count);
                    break;
                case "4": //returns to start 
                    return; // go back to welcome screen
                default: //any other input invalid 
                    System.out.println("Invalid input. Try again.");
            } // end switch 
        } //end while loop
    } // end method 

    public static int exploreMenu(Scanner scanner, String name, int[] inventory_count, int xp, Random rand) //explore menu method 
    { //open method 
            //display options to user 
            int playerHP = 100;
            xp = xp + Attack_start(name,scanner,rand,inventory_count,playerHP,xp );
            return xp;
    }//close method 

    public static void shopMenu(Scanner scanner) //open shop menu 
    { //open method 
        while (true) //while loop 
        {//open while loop 
            //display options to user 
            System.out.println("\n=== Shop Menu ===");
            System.out.println("You are in the shop.");
            System.out.print("Type 'menu' to return to Main Menu: ");
            //reads user input 
            String input = scanner.nextLine();
            //if loop for shop options 
            if (input.equalsIgnoreCase("menu")) 
            {//open 
                return;
            } //close 
            else 
            {//open 
                System.out.println("Invalid input. Type 'menu' to return.");//invalid choice 
            }//close 
        }//close while loop 
    }//close method 

    public static void itemsMenu(Scanner scanner) //opens item menu 
    { // opens method 
        while (true) //opens while loop 
        { //open 
            //displays options to user 
            System.out.println("\n=== Items Menu ===");
            System.out.println("Viewing your items...");
            System.out.print("Type 'menu' to return to Main Menu: ");
            //reads user input 
            String input = scanner.nextLine();
            //if loop to take input for items 
            if (input.equalsIgnoreCase("menu")) 
            { //open 
                return;
            }//close  
            else 
            {//open 
                System.out.println("Invalid input. Type 'menu' to return.");//invalid choice 
            }//close 
        }//close while loop 
    } // method 

    public static int Attack_start(String name, Scanner scanner, Random rand, int[] inventory_count, int playerHP, int xp){
        //start important variables
        String[] monster_names = new String[10];
        String[] attack_type = new String[10];
        String monsterName;
        int monsterHP;
        int attackNum = 0;

        Boolean fight = true;
        int missChance = 0;
        int damageMultiplyer = 0;

        //create names
        monster_names[0] = "Gene";
        monster_names[1] = "Scary Larry";
        monster_names[2] = "Mrs Winters";
        monster_names[3] = "Infernobug";
        monster_names[4] = "Wither";
        monster_names[5] = "Foulling";
        monster_names[6] = "Dawnfoot";
        monster_names[7] = "Haunthound";
        monster_names[8] = "Barbmorph";
        monster_names[9] = "Gutwing";

        //RNG
        monsterName = monster_names[(rand.nextInt(9))];
        monsterHP = rand.nextInt(100);
        monsterHP = monsterHP + 50;

        //attack types to mix up the text
        attack_type[0] = "The " + monsterName + " slashed you!";
        attack_type[1] = "The " + monsterName + " jumped you!";
        attack_type[2] = "The " + monsterName + " performed a jump attack!";
        attack_type[3] = "The " + monsterName + " threw their weapon at you!";
        attack_type[4] = "The " + monsterName + " punched you!";
        attack_type[5] = "The " + monsterName + " kicked you!";
        attack_type[6] = "The " + monsterName + " screached at you!";
        attack_type[7] = "The " + monsterName + " went for the knees!";
        attack_type[8] = "The " + monsterName + " gave a disaproving stare!";
        attack_type[9] = "The " + monsterName + " attacked you!";


        //start fight
        System.out.println("\nYou have encountered a " + monsterName + "!");
        while(fight){
            damageMultiplyer = damageMultiplyer -1;
            missChance = missChance -1;
            if(monsterHP <= 0){

                fight = false;
                System.out.println("\nYou killed the " + monsterName +" and won the battle!");
                double xp_rng = rand.nextDouble(2);
                xp_rng = xp_rng + 1;
                System.out.println("You earned " + Math.rint(xp + attackNum * xp_rng) + " Coins!");
                //calculate coins
                xp = (int) Math.rint(xp + attackNum * xp_rng); 
                return xp;

            }
            else if(playerHP <= 0){
                fight = false;
                System.out.println("\nYou lost the battle!");
                System.out.println("You earned no XP.");
                return 0;
            }
            else{
                //the menu
                System.out.println("\n"+name + " HP: " +playerHP +"\n" + monsterName + " HP: " + monsterHP);
                System.out.println("\nYour available options are: ");
                System.out.println("     Attack: a");
                System.out.println("  Inventory: b");
                System.out.println("Run attempt: c");

                //inputs
                String input = scanner.nextLine();

                //---------------------------------------------------------ATTACK FUNCTION
                if(input.equalsIgnoreCase("a")){
                    //---------------------------player attack
                    int crit = rand.nextInt(20);

                    attackNum = attackNum + 1;

                    int damage = rand.nextInt(15);
                    damage = damage + 15;

                    System.out.println("\n\n\n");
                    if(damageMultiplyer >= 1) {
                        damage = damage + 20;
                    }
                    if(crit == 15){
                        damage = damage + 20;
                        System.err.println("You performed a Crit!");
                    }
                    monsterHP = monsterHP - damage;
                    System.out.println("You did " + damage + " damage to the " + monsterName + ".\n");

                    if(monsterHP > 0){
                        playerHP = monsterAttack(rand, monsterName, attack_type, playerHP, missChance);
                    }

                }//-----------------------------------------------------------------------

                else if(input.equalsIgnoreCase("b")){
                    System.out.println("\n\nInventory:");
                    if(inventory_count[0] >= 1){
                        System.out.println("Healing potions: " + inventory_count[0] + " (a)");
                    }
                    if(inventory_count[1] >= 1){
                        System.out.println("  Speed potions: " + inventory_count[1] + " (b)");
                    }
                    if(inventory_count[2] >= 1){
                        System.out.println(" Damage potions: " + inventory_count[2] + " (c)");
                    }

                    if(inventory_count[0] == 0 && inventory_count[1] == 0 && inventory_count[2] == 0){
                        System.out.println("\nThere isnt anything in your inventory.");
                    }
                    else{
                        System.out.println("What would you like to use?");
                        String answer = scanner.nextLine();
                        if(answer.equalsIgnoreCase("a")){
                            inventory_count[0] = inventory_count[0] -1;
                            playerHP = playerHP + 40;
                            System.out.println("You drank a healing potion, your hp is now " + playerHP + "HP");
                        }
                        else if(answer.equalsIgnoreCase("b")){
                            inventory_count[1] = inventory_count[1] -1;
                            missChance = 3;
                            System.out.println("You drank a healing potion, the enemy has a harder time hitting you.");
                        }
                        else if(answer.equalsIgnoreCase("c")){
                            inventory_count[2] = inventory_count[2] -1;
                            damageMultiplyer = 3;
                            System.out.println("You drank a Damage potion, you now do more damage!");
                        }
                        else{
                            System.out.println("Returning...");
                        }

                    }
                    
                    if(monsterHP > 0){
                        playerHP = monsterAttack(rand, monsterName, attack_type, playerHP, missChance);
                    }
                }
                else if(input.equalsIgnoreCase("c")){

                    if(monsterHP > 0){
                        playerHP = monsterAttack(rand, monsterName, attack_type, playerHP, missChance);
                    }
                }
                else{
                    System.out.println("Please retry.");
                }
            }
        }
        return 0;
    }

    public static int monsterAttack(Random rand, String monsterName, String[] attack_type, int playerHP, int missChance){
        int crit = rand.nextInt(50);
        int miss = rand.nextInt(15);
        if(missChance >= 1){
            crit = rand.nextInt(80);
            miss = rand.nextInt(8);
        }
        if(miss == 5){
            System.out.println("The " + monsterName + " missed their attack!");
            return playerHP;
        }
        else{
            int damageTaken = rand.nextInt(15);
            damageTaken = damageTaken + 20;
            if(crit == 20){
                damageTaken = damageTaken + 20;
                System.out.println(attack_type[rand.nextInt(9)]);
                System.out.println("This was a crit!");
            }
            else{
                System.out.println(attack_type[rand.nextInt(9)]);
            }
            playerHP = playerHP - damageTaken;
            System.out.println("You took " + damageTaken + "HP.");
            return playerHP;
        }
    }

    public static void Inventory(int[] inventory_count){
        System.out.println("\n\nInventory:");
        if(inventory_count[0] >= 1){
            System.out.println("Healing potions: " + inventory_count[0]);
        }

        if(inventory_count[1] >= 1){
            System.out.println("  Speed potions: " + inventory_count[1]);
        }

        if(inventory_count[2] >= 1){
            System.out.println(" Damage potions: " + inventory_count[2]);
        }

        if(inventory_count[0] == 0 && inventory_count[1] == 0 && inventory_count[2] == 0){
            System.out.println("\nThere isnt anything in your inventory.");
        }
    }

    public static void Store(String name, Scanner scanner, Random rand, int xp, int[] inventory_count){
        //Healing potion, speed potion (chance to skip enemy turn), damage pot
        boolean shopping = true;
        int health_cost = rand.nextInt(10);
        health_cost = health_cost + 7;
        int speed_cost = rand.nextInt(12);
        speed_cost = speed_cost + 7;
        int damage_cost = rand.nextInt(20);
        damage_cost = damage_cost +10;
        while(shopping){
            System.out.println("\n\n////////////////\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\");
            System.out.println(" Welcome to the shop and drop!");
            System.out.println("\nWhat do you want today? we got plenty of potions on sale...\n");

            System.out.println("Coins: " + xp +"\n");
            System.out.println("Health Potion: " + health_cost + " Coins (a)");
            System.out.println(" Speed Potion: " + speed_cost + " Coins (b)");
            System.out.println("Damage Potion: " + damage_cost + " Coins (c)");
            System.out.println("Leave: (d)");

            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("a")) {
                if(!(inventory_count[0] >= 3)){
                    if(xp > health_cost){
                        System.out.println("You bought a health potion.");
                        xp = xp - health_cost;
                        inventory_count[0] = inventory_count[0] + 1;
                    }
                    else{
                        System.out.println("You dont have enough coins to buy this.");
                    }
                }
                else{
                    System.out.println("You cant fit anymore Health potions in your bag.");
                }
            }
            else if(input.equalsIgnoreCase("b")){
                if(!(inventory_count[1] >= 3)){
                    if(xp > speed_cost){
                        System.out.println("You bought a speed potion.");
                        xp = xp - speed_cost;
                        inventory_count[1] = inventory_count[1] + 1;
                    }
                    else{
                        System.out.println("You dont have enough coins to buy this.");
                    }
                }
                else{
                    System.out.println("You cant fit anymore Speed potions in your bag.");
                }
            }
            else if(input.equalsIgnoreCase("c")){
                if(!(inventory_count[2] >= 3)){
                    if(xp > damage_cost){
                        System.out.println("You bought a health potion");
                        xp = xp - health_cost;
                        inventory_count[2] = inventory_count[2] + 1;
                    }
                    else{
                        System.out.println("You dont have enough coins to buy this.");
                    }
                }
                else{
                    System.out.println("You cant fit anymore Damage potions in your bag.");
                }
            }
            else if(input.equalsIgnoreCase("d")){
                shopping = false;
            }
        }
    }
}