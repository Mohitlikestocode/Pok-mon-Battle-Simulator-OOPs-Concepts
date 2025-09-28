//Name - Sai Mohit Kotta
//Roll No - 2410110287
//Graded lab - 1
// Simple Pokémon Battle Simulator - Psyduck Class
// Date - 28/09/2025

package pokemon;

public class Psyduck extends Water {
    private int specialMoveDamage;  // Confusion attack!
    
    public Psyduck(String creatureName, int lifePoints, int specialMoveDamage) {
        super(creatureName, lifePoints);
        this.specialMoveDamage = specialMoveDamage;
        // Always looks confused but surprisingly powerful!
    }
    
    public int getSpecialMoveDamage() {
        return specialMoveDamage;
    }
    
    public void setSpecialMoveDamage(int specialMoveDamage) {
        this.specialMoveDamage = specialMoveDamage;
    }
}