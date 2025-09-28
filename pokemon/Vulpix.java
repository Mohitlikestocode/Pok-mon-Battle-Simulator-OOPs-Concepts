//Name - Sai Mohit Kotta
//Roll No - 2410110287
//Graded lab - 1
// Simple Pokémon Battle Simulator - Vulpix Class
// Date - 28/09/2025

package pokemon;

public class Vulpix extends Fire {
    private int specialMoveDamage;  // Fire Spin damage!
    
    public Vulpix(String creatureName, int lifePoints, int specialMoveDamage) {
        super(creatureName, lifePoints);
        this.specialMoveDamage = specialMoveDamage;
        // Such a cute fox Pokemon - but deadly in battle!
    }
    
    public int getSpecialMoveDamage() {
        return specialMoveDamage;
    }
    
    public void setSpecialMoveDamage(int specialMoveDamage) {
        this.specialMoveDamage = specialMoveDamage;
        // Annnddd I think it's true!??? Vulpix's flames are mesmerizing!
    }
}