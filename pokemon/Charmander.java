//Name - Sai Mohit Kotta
//Roll No - 2410110287
//Graded lab - 1
// Simple Pokémon Battle Simulator - Charmander Class
// Date - 28/09/2025

package pokemon;

public class Charmander extends Fire {
    private int specialMoveDamage;  // Ember attack power!
    
    public Charmander(String creatureName, int lifePoints, int specialMoveDamage) {
        super(creatureName, lifePoints);
        this.specialMoveDamage = specialMoveDamage;
        // Classic starter choice - can't go wrong with Charmander!
    }
    
    public int getSpecialMoveDamage() {
        return specialMoveDamage;
    }
    
    public void setSpecialMoveDamage(int specialMoveDamage) {
        this.specialMoveDamage = specialMoveDamage;
    }
}