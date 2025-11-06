import java.util.ArrayList;
import java.util.Scanner;

public class Lab_11_ListMaker {
    // Put stuff here that has to have class level scope so it can be seen by all the methods
    private static ArrayList<String> lines = new ArrayList<>();
    final static String MENU_PROMPT = "Enter A - Add | D - Delete | I - Insert | P - Print | Q - Quit";
    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {

        String cmd = ""; // one of the legal commands

        /*
        Aa is for Add
        Dd is for Delete
        Ii is for Insert
        Pp is for Print
        Qq is for Quit
         */

        //List Maker Class
        boolean done = false;

        do{
            //Display the current list
            showList();
            //display the menu
            showMenu();

            cmd = SafeInput.getRegExString(in, "Enter Menu choice", "[AaDdIiPpQq]").toUpperCase();

            switch (cmd){
                case "A":
                    System.out.println("You chose to add an item");
                    addItem();
                    break;
                case "D":
                    System.out.println("You chose to delete an item");
                    if(lines.size() == 0){
                        System.out.println("There are no items on the list");
                    }
                    else{
                        int itemNum = SafeInput.getRangedInt( in, "Enter the location to delete", 1, lines.size());
                        itemNum--;
                        String removedItem = lines.remove(itemNum);
                        System.out.println("Item removed: " + removedItem);
                    }
                    break;
                case "I":
                    System.out.println("You chose to insert an item");
                    int itemNum = SafeInput.getRangedInt( in, "Enter the location to insert[1 - " + lines.size() + "]", 1, lines.size());
                    itemNum--;
                    String item = SafeInput.getNonZeroLenString( in, "Enter the item to insert into the list: ");
                    lines.add(itemNum, item);
                    break;
                case "P":
                    System.out.println("You chose to print an item");
                    showList();
                    break;
                case "Q":
                    System.out.println("You chose to quit");
                    done = true;
                    break;
            }
        }
        while(!done);
    }

    private static void showList(){
        System.out.println("\n--------------------------------------------------------------");
        if(lines.size() == 0){
            System.out.println("The list is empty");
            return;
        }
        else{
            for(int l = 0; l < lines.size(); l++){
                System.out.printf("%2d %-75s\n", l + 1, lines.get(l));
            }
        }
        System.out.println("\n--------------------------------------------------------------");
    }
    private static void showMenu(){
        System.out.println("--------------------------------------------------------------");
        System.out.println(MENU_PROMPT);
        System.out.println("--------------------------------------------------------------");

    }
    private static void addItem(){
        String item = SafeInput.getNonZeroLenString(in, "Enter the item to add: ");
        lines.add(item);
    }
}
