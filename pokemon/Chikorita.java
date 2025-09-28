//Name - Sai Mohit Kotta
//Roll No - 2410110287
//Graded lab - 1
// Simple Pokémon Battle Simulator - Chikorita Class
// Date - 28/09/2025

package pokemon;

public class Chikorita extends Grass {
    private int specialMoveDamage;  // Razor Leaf damage!
    
    public Chikorita(String creatureName, int lifePoints, int specialMoveDamage) {
        super(creatureName, lifePoints);
        this.specialMoveDamage = specialMoveDamage;
        // Johto's grass starter - so adorable yet fierce!
    }
    
    public int getSpecialMoveDamage() {
        return specialMoveDamage;
    }
    
    public void setSpecialMoveDamage(int specialMoveDamage) {
        this.specialMoveDamage = specialMoveDamage;
    }
}