//Name - Sai Mohit Kotta
//Roll No - 2410110287
//Graded lab - 1
// Simple Pokémon Battle Simulator - Pikachu Class
// Date - 28/09/2025

package pokemon;

public class Pikachu extends Pokemon {
    private int specialMoveDamage;  // Thunderbolt power!
    
    public Pikachu(String creatureName, int lifePoints, int specialMoveDamage) {
        super(creatureName, lifePoints);
        this.specialMoveDamage = specialMoveDamage;
        // The most famous Pokemon ever - Pika pika!
    }
    
    @Override
    public String getType() {
        return "Electric";
        // Annnddd I think it's true!??? Electric types are shockingly good!
    }
    
    public int getSpecialMoveDamage() {
        return specialMoveDamage;
    }
    
    public void setSpecialMoveDamage(int specialMoveDamage) {
        this.specialMoveDamage = specialMoveDamage;
    }
}