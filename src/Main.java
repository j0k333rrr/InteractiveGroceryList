import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    public static void main() {

        List<String> groceryList = new ArrayList<>();

        boolean flag = true;


        while (flag) {
            printActions();

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> insertItems(groceryList);
                case 2 -> removeItems(groceryList);
                default -> flag = false;
            }

            groceryList.sort(Comparator.naturalOrder());
            System.out.println(groceryList);
        }
    }

    public static void printActions() {

        String textMenu = """
                Available actions:
                0 - to shutdown
                1 - to add item(s) to list (comma delimited list)
                2 - to remove any items (comma delimited list)
               
                Enter a number for which action you want to do:\s""";

        System.out.print(textMenu);
    }

    public static void insertItems(List<String> groceryList) {

        System.out.println("Add item(s) [separate items by comma]:");
        String[] items = scanner.nextLine().split(",");

        // groceryList.addAll(List.of(items));
        // The addAll() method take white spaces into account
        // white spaces take precedence over letters

        for (String item : items) {
            // remove white spaces
            item = item.trim();

            // Delete duplicates
            if (!groceryList.contains(item)) {
                groceryList.add(item);
            }
        }
    }

    public static void removeItems(List<String> groceryList) {

        System.out.println("Remove item(s) [separate items by comma]:");
        String[] items = scanner.nextLine().split(",");

        // groceryList.removeAll(List.of(items));
        // The removeAll() method take white spaces into account
        // white spaces take precedence over letters

        for (String item : items) {
            // remove white spaces
            item = item.trim();

            // check for the presence of the item
            boolean presence = groceryList.remove(item);
            if (!presence) {
                System.out.println("The item " + item + " is not present in the grocery list");
            }
        }
    }
}