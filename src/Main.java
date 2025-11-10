import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static ArrayList<String> myArrList = new ArrayList<>();
    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        boolean done = false;
        String cmd;


        do {
            displayList();
            displayMenu();


            cmd = SafeInput.getRegExString(in, "Enter command [A, D, I, P, Q]: ", "[AaDdIiPpQq]");

            if (cmd.equalsIgnoreCase("A")) {
                addItem();
            } else if (cmd.equalsIgnoreCase("D")) {
                deleteItem();
            } else if (cmd.equalsIgnoreCase("I")) {
                insertItem();
            } else if (cmd.equalsIgnoreCase("P")) {
                printList();
            } else if (cmd.equalsIgnoreCase("Q")) {
                done = quitProgram();
            }

        } while (!done);

        System.out.println("Goodbye!");
    }



    private static void addItem() {
        String item = SafeInput.getNonZeroLenString(in, "Enter item to add: ");
        myArrList.add(item);
        System.out.println("Added: " + item);
    }

    private static void deleteItem() {
        if (myArrList.isEmpty()) {
            System.out.println("List is empty — nothing to delete.");
            return;
        }

        printListNumbered();
        int choice = SafeInput.getRangedInt(in, "Enter item number to delete: ", 1, myArrList.size());
        String removed = myArrList.remove(choice - 1);
        System.out.println("Deleted: " + removed);
    }

    private static void insertItem() {
        if (myArrList.isEmpty()) {
            System.out.println("List is empty — inserting at position 1.");
        } else {
            printListNumbered();
        }

        int pos = SafeInput.getRangedInt(in, "Enter position to insert (1 to " + (myArrList.size() + 1) + "): ", 1, myArrList.size() + 1);
        String item = SafeInput.getNonZeroLenString(in, "Enter item to insert: ");
        myArrList.add(pos - 1, item);
        System.out.println("Inserted: " + item + " at position " + pos);
    }

    private static void printList() {
        if (myArrList.isEmpty()) {
            System.out.println("The list is empty.");
        } else {
            System.out.println("\n--- Current List ---");
            for (String s : myArrList) {
                System.out.println(s);
            }
        }
    }

    private static boolean quitProgram() {
        boolean confirm = SafeInput.getYNConfirm(in, "Are you sure you want to quit?");
        return confirm;
    }



    private static void displayList() {
        System.out.println("\n=== CURRENT LIST ===");
        if (myArrList.isEmpty()) {
            System.out.println("[Empty]");
        } else {
            for (int i = 0; i < myArrList.size(); i++) {
                System.out.printf("%d: %s%n", i + 1, myArrList.get(i));
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("A – Add an item");
        System.out.println("D – Delete an item");
        System.out.println("I – Insert an item");
        System.out.println("P – Print the list");
        System.out.println("Q – Quit");
    }

    private static void printListNumbered() {
        System.out.println("\n--- Numbered List ---");
        for (int i = 0; i < myArrList.size(); i++) {
            System.out.printf("%d: %s%n", i + 1, myArrList.get(i));
        }
    }
}
