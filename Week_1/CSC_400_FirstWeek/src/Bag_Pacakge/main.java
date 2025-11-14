package Bag_Pacakge;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        
    	//Creating instance of Scanner for user input 
        Scanner input = new Scanner(System.in);
        	  
		// Create an instance of the Bag class
        Bag<String> myBag = new Bag<>();
        
        
     // ---------------- Adding SECTION -----------------
        System.out.print("Do you want to add items to your shopping Bag? ");
        char answer = input.next().charAt(0);
        input.nextLine(); // consume leftover newline

        if (answer == 'y' || answer == 'Y') {

            String inputItem;  //declaring local variable inputItem

            while (true) {
                System.out.print("Enter an item or type 'stop' to stop: ");
                inputItem = input.nextLine();

                if (inputItem.equalsIgnoreCase("stop")) {
                    break;
                }
                myBag.addItem(inputItem); //invoking addItem method to add item
            }

            System.out.println("\nYour bag: " + myBag);  //displaying the Bag contents after adding
            
            System.out.println("Check if the Bag contains 'Apple': " + myBag.containsItem("Apple"));
            System.out.println("Count number of 'Apple': " + myBag.countItem("Apple"));

            // ---------------- REMOVAL SECTION -----------------
            System.out.print("\nDo you want to remove items from your shopping Bag? ");
            char answer2 = input.next().charAt(0);
            input.nextLine(); 

            if (answer2 == 'y' || answer2 == 'Y') {
                String inputItem2;  //declaring local variable inputItem2

                while (true) {
                    System.out.print("Enter an item to be removed or type 'stop' to stop: ");
                    inputItem2 = input.nextLine();

                    if (inputItem2.equalsIgnoreCase("stop")) {
                        break;
                    }
                    myBag.removeItem(inputItem2);  //invoking removeItem method to remove item
                } //End of while loop
            } //End of inner IF-Statement

            System.out.println("\nFinal bag contents removal: " + myBag);   //Display contents after removal

        } //End of Outer IF-Statement 
        
        else { System.out.println("You selected NO... Good Bye"); }

        input.close();  //No more input command from user
        
    } //End of main method 
} //End of main class 
