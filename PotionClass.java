import java.util.Scanner;

public class PotionClass {
    
    private static Scanner scanner = new Scanner(System.in);

    // TODO: Add new ingredients
    /* Possible ingredients (you may make up your own, too):
     * ("Bicorn Horn", 5)
     * ("Dragon Blood", 7)
     * ("Armadillo Bile", 10)
     * ("Wormwood Essence", 4)
     * ("Moonstone", 3)
     * ("Fries", 4)
     */

    /*
    yarrow (5)
    nightshade (6)
    nettles (3)
    mandrake root (4)
    cat's whisker (7)
    dragon's tears (9)
    */

    public static int checkInt(int max) {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Please input an integer: ");
            scanner.nextLine();
            // also has to check if in range
        }

        //infinite loop on correct input

        int count = scanner.nextInt();
        scanner.nextLine();

        if (count > max || count < 1) {
            System.out.print("Invalid input. Please input an integer between 1 and " + max + ": ");
            return checkInt(max);
        }
        
        return count;
    }

    public static void main(String[] args) {

        // TODO: Create a new potion
        Potion potion = new Potion();

        // TODO: Prompt the user about ingredient options
        System.out.println("Choose three ingredients to add to your potion:");
        System.out.println("(1) Yarrow");
        System.out.println("(2) Nightshade");
        System.out.println("(3) Nettles");
        System.out.println("(4) Mandrake Root");
        System.out.println("(5) Cat's Whiskers");
        System.out.println("(6) Dragon's Tears");

        System.out.println();

        System.out.print("Select first ingredient: ");
        //int firstIng = scanner.nextInt();
        int firstIng = checkInt(6);
        //scanner.nextLine();
        potion.addIngredient(firstIng);
        System.out.println("Strength is now: " + potion.getStrength());

        System.out.println();
        System.out.print("Select second ingredient: ");
        //int secondIng = scanner.nextInt();
        int secondIng = checkInt(6);
        //scanner.nextLine();
        potion.addIngredient(secondIng);
        System.out.println("Strength is now: " + potion.getStrength());

        System.out.println();
        System.out.print("Select third ingredient: ");
        //int thirdIng = scanner.nextInt();
        int thirdIng = checkInt(6);
        //scanner.nextLine();
        potion.addIngredient(thirdIng);
        System.out.println("Strength is now: " + potion.getStrength());

        // Prompt the user to stir and heat the potion
        System.out.println();
        System.out.println();
        System.out.println("Now we need to stir and heat the potion.");
        System.out.println("How many times would you like to stir the potion? (1-3)");
        System.out.println();
        System.out.print("Input number of stirs: ");
        int numStirs = checkInt(3);
        //scanner.nextLine();
        potion.stirPotion(numStirs);

        System.out.println();
        System.out.println();
        System.out.println("By how much would you like to heat your potion? (1-3)");
        System.out.println("Careful! It might explode.");
        System.out.println();
        System.out.print("Input heating level: ");
        int numHeats = checkInt(3);
        //scanner.nextLine();
        potion.heatPotion(numHeats);

        // Evaluate the potion and print the result
        System.out.println();
        System.out.println();
        System.out.print("Potion Result: ");
        potion.evaluatePotion();

        scanner.close();
    }

    // TODO: Add separate methods to read user input

    // TODO: Implement selectIngredients(...)
    // Allow the user to choose ingredients
    // Prompt the user again for invalid choices

    // TODO: Implement stirPotion(...)
    // to prompt the user on how often they would like to stir the potion
    // Then stir the potion as many times

    // TODO: Implememt heatPotion(...)
    // That prompts the user to input the heat level of the potion
}
