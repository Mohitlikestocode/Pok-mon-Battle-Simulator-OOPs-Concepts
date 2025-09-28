//Name - Sai Mohit Kotta
//Roll No - 2410110287
//Graded lab - 1
// Simple Pokémon Battle Simulator - Fire Type Abstract Class
// Date - 28/09/2025

package pokemon;

// Fire type abstract class - these guys are hot! 🔥
public abstract class Fire extends Pokemon {
    public Fire(String creatureName, int lifePoints) {
        super(creatureName, lifePoints);
        // Fire Pokemon initialized - burning bright!
    }
    
    @Override
    public String getType() {
        return "Fire";
        // Annnddd I think it's true!??? Fire types are the best for offense!
    }
}