import java.util.Random;
import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);
    Random rand = new Random();

public static void main(String[] args) {
    String[] inventory = new String[10]; // Inventory array
    boolean[] searched = new boolean[10]; // To keep track of searched items
    String currentRoom = "cell"; // The game starts in the Cell
    int health = 100; // Player's health
    boolean hasKey = false; // Does the player have the key?
    boolean finished = false; // Is the game finished?
    int Ehealth = 100; // Enemy's health

    // there are for me to know if its thier first time in the room, so i know what to print
    int cellAmount = 0;
    int hallwayAmount = 0;
    int showerAmount = 0;
    int start =0;
    boolean cellSearched = false;

    int searchAmount = 0;
    String action;
    String action2;

    while (finished == false){
        System.out.println("-----------------------------------");
        System.out.println("--- Location: " + currentRoom + " ---");
        System.out.println("Health: " + health);
        System.out.println("Key: " + (hasKey ? "found" : "not found yet"));
        

    switch (currentRoom) {
        case "cell":
            if (cellAmount == 0) {
                System.out.println("You spawned in a prison cell. you could either explore your cell or explore other locations.");
                action2 = input.nextLine();
                while (!action2.equalsIgnoreCase("explore cell") && !action2.equalsIgnoreCase("explore other locations")) {
                    System.out.println("Invalid action. Please choose 'explore cell' or 'explore other locations'.");
                    action2 = input.nextLine();
                }
                if (action2.equalsIgnoreCase("explore cell")) {
                    System.out.println("You look around and see a bed, a small table, a toilet, and a vent on the wall.");
                    System.out.println("What would you like to do? (search bed, search table, search toilet, search vent)");
                    action = input.nextLine();

                        while(!action.equalsIgnoreCase("search bed") && !action.equalsIgnoreCase("search table") && !action.equalsIgnoreCase("search toilet") && !action.equalsIgnoreCase("search vent")){
                        System.out.println("Invalid action. Please choose 'search bed', 'search table', 'search toilet', or 'search vent'.");
                        action = input.nextLine();
                        }
                        if (action.equalsIgnoreCase("search bed")) {
                        System.out.println("you look under the bed and find a hidden note that says 'The key is in the security hub.");
                        searched[0] = true;

                        } else if (action.equalsIgnoreCase("search table")) {
                        System.out.println("You found a small knife under the table!");
                        searched[1] = true;
                        inventory[0] = "small knife";
                        System.out.println("Small knife added to inventory.");

                        } else if (action.equalsIgnoreCase("search toilet")) {
                        System.out.println("You found nothing in the toilet.");
                        searched[2] = true;

                        } else if (action.equalsIgnoreCase("search vent")) {
                        System.out.println("You managed to break the vent cover and you can use it as a shield!");
                        searched[3] = true;
                        inventory[1] = "shield";
                        System.out.println("Shield added to inventory.");

                        } else {
                        System.out.println("Invalid action. You return to the center of the cell.");
                        }

                        cellAmount++;

                    } else if (action2.equalsIgnoreCase("explore other locations")) {

                    System.out.println("You leave the cell and enter the hallway.");

                    currentRoom = "hallway";

                    if(searched[0] && searched[1] && searched[2] && searched[3]) {
                        cellSearched = true;
                    }

                    break;
                }
                
            
            }else {
                System.out.println("You are back in the dark cell.");
                if(cellSearched) {
                    System.out.println("You have already searched everything in the cell, you should probably explore other locations.");
                    System.out.println("You leave the cell and enter the hallway.");

                    currentRoom = "hallway";
                } else if(!searched[0]){
                    System.out.println("You haven't searched the bed yet.");
                }

                if(!searched[1]){
                    System.out.println("You haven't searched the table yet.");
                }

                if(!searched[2]){
                    System.out.println("You haven't searched the toilet yet.");
                }

                if(!searched[3]){
                    System.out.println("You haven't searched the vent yet.");
            }
        
            if(searched[0] && searched[1] && searched[2] && searched[3]) {
                        cellSearched = true;
            }

            break;
        }

        case "hallway":
            
            System.out.println("You are in a long hallway. There are doors to the east and west.");
            
        case "The Showers":

        
            System.out.println("You are in the showers. It's slippery here. There is a door to the south.");
            break;


        case "Guard Room":
            System.out.println("You are in the guard room. A guard is here!");
            break;


        case "The Security Hub":
            System.out.println("You are in the security hub. There is a key on the table.");
            break;
    }
}
}
}
