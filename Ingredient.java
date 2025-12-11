public class Ingredient {
    // TODO: Implement Ingredient. Add useful variables, methods, getters, setters (if needed), and constructor(s)
    // Hint: An ingredient has a name and an effect (should be max. 10) on the potion's strength

    private String type = "N/A";
    private int strength = 0;

    /*
    yarrow (5)
    nightshade (6)
    nettles (3)
    mandrake root (4)
    cat's whisker (7)
    dragon's tears (9)
    */

    public Ingredient() {

    }

    public Ingredient(String type, int strength) {
        this.type = type;
        this.strength = strength;
    }

    public String getType() {
        return this.type;
    }

    public int getStrength() {
        return this.strength;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setStrength(int strength) {
        this.strength = strength;    
    }
}
