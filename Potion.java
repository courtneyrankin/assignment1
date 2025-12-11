import java.util.Random;

// TODO: Implement Potion. Add useful variables, methods, getters, setters (if needed), and constructor(s)
public class Potion {
    /*
     * Hint: A potion should have a strength and quality,
     * (optional: an indicator of whether it has been ruined)
     * Ingredients do not need to be stored within the Potion class!
     */

    Random rand = new Random();

    private int strength = 0;
    private int quality = 0;
    private boolean isRuined = false;

    public Potion() {

    }

    public Potion(int strength, int quality, boolean isRuined) {
        this.strength = strength;
        this.quality = quality;
        this.isRuined = isRuined;
    }

    public int getStrength() {
        return this.strength;
    }

    public int getQuality() {
        return this.quality;
    }

    /*
    yarrow (5)
    nightshade (6)
    nettles (3)
    mandrake root (4)
    cat's whisker (7)
    dragon's tears (9)
    */

    // TODO: Implement addIngredient(...)
    // The ingredient's effect should be added to the potion's strength
    public void addIngredient(int ingType) {
        Ingredient ing = new Ingredient();

        switch (ingType) {
            case 1: ing.setType("Yarrow");
                    ing.setStrength(5);
                    break;
            case 2: ing.setType("Nightshade");
                    ing.setStrength(6);
                    break;
            case 3: ing.setType("Nettles");
                    ing.setStrength(3);
                    break;
            case 4: ing.setType("Mandrake Root");
                    ing.setStrength(4);
                    break;
            case 5: ing.setType("Cat's Whiskers");
                    ing.setStrength(7);
                    break;
            case 6: ing.setType("Dragon's Tears");
                    ing.setStrength(9);
                    break;
        }

        System.out.println("Added " + ing.getType() + " to the potion.");
        this.strength += ing.getStrength();
    }

    // TODO: Implement stirPotion(...)
    // Stir the potion with a random effect: add a random value between 1 and 5 to its strength
    public void stirPotion(int count) {
        int stirAdd;
        for (int i = 1; i <= count; i++) {
            stirAdd = rand.nextInt(5) + 1;
            this.strength += stirAdd;
            System.out.println("Potion Stirred (" + i + "/" + count + "). Potion strength is now " + this.strength + ".");
        }

        //int stirAdd = rand.nextInt(5) + 1;
        //this.strength += stirAdd;

    }

    // TODO: Implement heatPotion(...)
    // Heat the potion with a random effect: add a random value between 0 and 7 to its quality
    public void heatPotion(int count) {
        int heatAdd;
        for (int i = 1; i <= count; i++) {
            heatAdd = rand.nextInt(8);
            this.quality += heatAdd;
            System.out.println("Potion Heated (" + i + "/" + count + "). Potion quality is now " + this.quality + ".");
        }
        //this.quality += rand.nextInt(8);
    }

    // TODO: Implement evaluatePotion(...)
    /*
     * Decide the potion's final outcome:
     * Criteria:
     * 1. Trigger CauldronEvent — if it explodes, the potion is ruined.
     * 2. Otherwise, check its strength & quality:
     *    If the strength is greater than 15 and the quality is greater than 3, it is brewed perfectly
     *    If the potion is not ruined and its strength is less than 15 but greater than
     *      10 and the quality is greater than 3, the potion is a bit unstable but ok
     *    Otherwise, the potion is ruined.
     * 
     *  Optional: Feel free to add creative messages or extra effects!
     */
    /*public int ratePotion() {
        // returns 0 if ruined
        // returns 1 if unstable but ok (10 < strength < 15 && quality > 3)
        // returns 2 if perfect (strength > 15 && quality > 3)
        if (this.quality > 3) {
            if (this.strength > 15) {
                return 2;
            } else if (this.strength > 10) {
                return 1;
            }
        }
        return 0;
    }*/

    public void evaluatePotion() {
        if (this.quality > 3) {
            if (this.strength > 15) {
                System.out.println("This potion is perfect!");
            } else if (this.strength > 10) {
                System.out.println("This potion is a bit unstable but works.");
            }
            return;
        }
        this.isRuined = true;
        System.out.println("This potion is ruined!");


        /*switch (rating) {
            case 0: 
                this.isRuined = true;
                System.out.println("This potion is ruined!");
                break;
            case 1:
                System.out.println("This potion is a bit unstable but works.");
                break;
            case 2:
                System.out.println("This potion is perfect!");
                break;
        }*/
    }
}
