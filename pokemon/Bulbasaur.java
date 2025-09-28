//Name - Sai Mohit Kotta
//Roll No - 2410110287
//Graded lab - 1
// Simple Pokémon Battle Simulator - Bulbasaur Class
// Date - 28/09/2025

package pokemon;

public class Bulbasaur extends Grass {
    private int specialMoveDamage;  // Vine Whip strength!
    
    public Bulbasaur(String creatureName, int lifePoints, int specialMoveDamage) {
        super(creatureName, lifePoints);
        this.specialMoveDamage = specialMoveDamage;
        // Pokemon #001 - the original grass starter!
    }
    
    public int getSpecialMoveDamage() {
        return specialMoveDamage;
    }
    
    public void setSpecialMoveDamage(int specialMoveDamage) {
        this.specialMoveDamage = specialMoveDamage;
        // These vines pack a punch!
    }
}