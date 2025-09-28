//Name - Sai Mohit Kotta
//Roll No - 2410110287
//Graded lab - 1
// Simple Pokémon Battle Simulator - Grass Type Abstract Class
// Date - 28/09/2025

package pokemon;

// Grass type abstract class - nature's warriors 🌿
public abstract class Grass extends Pokemon {
    public Grass(String creatureName, int lifePoints) {
        super(creatureName, lifePoints);
        // Growing strong like a mighty tree!
    }
    
    @Override
    public String getType() {
        return "Grass";
    }
}